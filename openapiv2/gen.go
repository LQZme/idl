package main

import (
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"path/filepath"
	"strings"
)

var scanDir = flag.String("d", ".", "指定遍历的目录")
var outFile = flag.String("o", "merged.swagger.json", "指定输出的文件地址")

func main() {
	flag.Parse()

	mergedDocument := &Document{
		Swagger: "2.0",
		Info: &DocumentInfo{
			Version: "v1",
			Title:   "素问智慧中医API文档",
		},
		Host:        "i-js.yzygs.com",
		BasePath:    "/api-gateway",
		Schemes:     []string{"http"},
		Consumes:    []string{"application/json"},
		Produces:    []string{"application/json"},
		Paths:       make(map[string]map[string]*PathItem),
		Definitions: make(map[string]any),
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
			curDocument := &Document{}
			err = json.Unmarshal(body, curDocument)
			if err != nil {
				panic(err)
			}
			if len(curDocument.Paths) == 0 {
				return nil
			}
			for apiPath, apiInfo := range curDocument.Paths {
				mergedDocument.Paths[apiPath] = apiInfo
			}
			for definitionsName, definitionsNameInfo := range curDocument.Definitions {
				mergedDocument.Definitions[definitionsName] = definitionsNameInfo
			}
		}
		return nil
	})
	if err != nil {
		panic(err)
	}
	mergedDocumentBody, err := json.Marshal(mergedDocument)
	if err != nil {
		panic(err)
	}
	dst := bytes.NewBuffer([]byte{})
	err = json.Indent(dst, mergedDocumentBody, "", "\t")
	if err != nil {
		panic(err)
	}

	err = os.WriteFile(*outFile, dst.Bytes(), 0644)
	if err != nil {
		panic(err)
	}
}

type Document struct {
	Swagger     string                          `json:"swagger,omitempty"`
	Info        *DocumentInfo                   `json:"info,omitempty"`
	Host        string                          `json:"host,omitempty"`
	BasePath    string                          `json:"basePath,omitempty"`
	Schemes     []string                        `json:"schemes,omitempty"`
	Consumes    []string                        `json:"consumes,omitempty"`
	Produces    []string                        `json:"produces,omitempty"`
	Paths       map[string]map[string]*PathItem `json:"paths,omitempty"`
	Definitions map[string]any                  `json:"definitions,omitempty"`
}
type DocumentInfo struct {
	Version string `json:"version,omitempty"`
	Title   string `json:"title,omitempty"`
	License struct {
		Name string `json:"name,omitempty"`
	} `json:"license,omitempty"`
}

type PathItem struct {
	Summary     string                `json:"summary,omitempty"`
	OperationID string                `json:"operationId,omitempty"`
	Tags        []string              `json:"tags,omitempty"`
	Parameters  []*PathItemParameters `json:"parameters,omitempty"`
	Responses   any                   `json:"responses,omitempty"`
}

type PathItemParameters struct {
	Name        string `json:"name,omitempty"`
	In          string `json:"in,omitempty"`
	Description string `json:"description,omitempty"`
	Required    bool   `json:"required,omitempty"`
	Type        string `json:"type,omitempty"`
	Format      string `json:"format,omitempty"`
}
