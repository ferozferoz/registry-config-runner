package com.example.SpringDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;


@Service
public class ApplyConfigService {
    @Value("${folder.name}")
    String folderName;
    @Value("${api.data-quality}")
    String dataQualityApi;
    @Value("${api.dataset-registry}")
    String datasetRegistryApi;

    @Autowired
    private ResourcePatternResolver resourcePatternResolver;
    public void applyConfig() throws IOException {
        System.out.println("applying folder "+ folderName);
        /*recursive file paths under jira folder name */
        Resource[] resources = resourcePatternResolver.getResources("classpath*:/"+folderName+"/**");
        for (Resource resource : resources) {
            if (resource.exists()) {
                /* check if the */
                if (resource.isReadable()) {
                    System.out.println("File to be read: " + resource.getFile());
                    // Example: Read content of a file
                    try (var inputStream = resource.getInputStream()) {
                        // Process the input stream (e.g., read content into a String)
                        String content = new String(inputStream.readAllBytes());
                        callApi(content,resource.getFile().toString());
                    }catch (Exception ex){
                        ex.printStackTrace();
                    }
                }
            }
        }

    }
    public void callApi(String json, String filePath){
        String url="";
        if(filePath.contains("data-quality")){
                url = dataQualityApi;
        } else if (filePath.contains("dataset-registry")) {
            url = datasetRegistryApi;
        }
        System.out.println("api called: "+url+" with parameter: "+ json);

    }
}
