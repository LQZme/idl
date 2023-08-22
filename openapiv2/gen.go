package main

import (
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"path/filepath"
	"sort"
	"strings"
)

func main() {

	// 定义命令行参数
	scanDir := flag.String("d", ".", "指定遍历的目录")
	outFile := flag.String("o", "README.md", "指定输出的文件地址")
	// 解析参数
	flag.Parse()

	apis := &Apis{
		paths: make([]string, 0),
		items: make(map[string][]*ApiInfo),
	}

	// 遍历目录
	err := filepath.Walk(*scanDir, func(path string, info os.FileInfo, err error) error {
		if err != nil {
			return err
		}
		// 检查文件是否以.swagger.json结尾
		if strings.HasSuffix(path, ".swagger.json") {
			fmt.Println(path)
			body, err := os.ReadFile(path)
			if err != nil {
				panic(err)
			}
			swagger := &SwaggerStruct{}
			err = json.Unmarshal(body, swagger)
			if err != nil {
				panic(err)
			}
			if len(swagger.Paths) == 0 {
				return nil
			}
			apis.paths = append(apis.paths, path)
			for httpPath, httpPathInfo := range swagger.Paths {
				for httpMethod, operation := range httpPathInfo {
					apis.items[path] = append(apis.items[path], &ApiInfo{
						Method:  strings.ToUpper(httpMethod),
						Path:    httpPath,
						Summary: operation.Summary,
					})
				}
			}

		}
		return nil
	})

	if err != nil {
		fmt.Printf("遍历目录失败: %v", err)
		return
	}

	buf := bytes.NewBuffer([]byte{})

	for _, path := range apis.paths {
		item := apis.items[path]
		_, err = buf.WriteString(fmt.Sprintf("### [%s](%s)\n", path, path))
		if err != nil {
			panic(err)
		}

		sort.Slice(item, func(i, j int) bool {
			return fmt.Sprintf("- [%s] %s %s", item[i].Method, item[i].Path, item[i].Summary) < fmt.Sprintf("- [%s] %s %s", item[j].Method, item[j].Path, item[j].Summary)
		})
		for _, cur := range item {
			_, err = buf.WriteString(fmt.Sprintf("- [%s] %s %s\n", cur.Method, cur.Path, cur.Summary))
			if err != nil {
				panic(err)
			}
		}
		_, err = buf.WriteString("---\n")
		if err != nil {
			panic(err)
		}
	}

	err = os.WriteFile(*outFile, buf.Bytes(), 0644)
	if err != nil {
		panic(err)
	}
}

type Apis struct {
	paths []string
	items map[string][]*ApiInfo
}

type ApiInfo struct {
	Method  string
	Path    string
	Summary string
}

type SwaggerInfo struct {
	Title   string `json:"title"`
	Version string `json:"version"`
}

type SwaggerOperation struct {
	Summary     string `json:"summary"`
	OperationId string `json:"operationId"`
}

type SwaggerStruct struct {
	Swagger string                                 `json:"swagger"`
	Info    SwaggerInfo                            `json:"info"`
	Paths   map[string]map[string]SwaggerOperation `json:"paths"`
}
