package com.github.repo.controller;

import com.example.demo.Test.Services.RepoService;
import com.example.demo.Test.doman.RepoDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import javax.annotation.Resource;

@RestController
@RequestMapping("/repositories")
public class RepoController {
    @Resource
    private RepoService repoService;

    /**
     * GET /repositories/{owner}/{repository-name}
     * @param owner
     * @param repoName
     * @return
     */
    @GetMapping("/{owner}/{repository-name}")
    public ResponseEntity<RepoDto> getRepoDetails(
            @PathVariable("owner") String owner,
            @PathVariable("repository-name") String repoName
    ) {
        try {
            RepoDto repoDto = repoService.getRepoDetails(owner, repoName);
            return ResponseEntity.ok(repoDto);
        } catch (HttpClientErrorException.NotFound e) {
            // 仓库不存在：返回404
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            // 其他异常：返回500
            return ResponseEntity.internalServerError().build();
        }
    }
}