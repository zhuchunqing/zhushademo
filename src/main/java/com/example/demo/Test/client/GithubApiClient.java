package com.example.demo.Test.client;

import com.example.demo.Test.doman.RepoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Component
public class GithubApiClient {
    private final RestTemplate restTemplate;

    @Value("${github.api.base-url}")
    public String githubApiBaseUrl;

    // 构造器注入依赖
    public GithubApiClient(RestTemplate restTemplate, String githubApiBaseUrl) {
        this.restTemplate = restTemplate;
        this.githubApiBaseUrl = githubApiBaseUrl;
    }

    /**
     * 调用GitHub API获取仓库详情
     * @param owner 仓库所有者
     * @param repoName 仓库名称
     * @return 封装后的RepoDto
     * @throws HttpClientErrorException 仓库不存在时抛出404
     */
    public RepoDto fetchRepoFromGithub(String owner, String repoName) {
        String apiUrl = String.format("%s/%s/%s", githubApiBaseUrl, owner, repoName);

        try {
            // 调用GitHub API并映射到内部类（仅保留需要的字段）
            GithubRepoResponse response = restTemplate.getForObject(apiUrl, GithubRepoResponse.class);
            if (response == null) {
                throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "GitHub API返回空响应");
            }

            // 转换为对外的DTO
            return new RepoDto(
                    response.getFull_name(),
                    response.getDescription(),
                    response.getClone_url(),
                    response.getStargazers_count(),
                    response.getCreated_at()
            );
        } catch (HttpClientErrorException e) {
            // 透传GitHub API的错误状态码
            throw e;
        }
    }

    // 内部类：映射GitHub API响应（仅包含需要的字段）
    private static class GithubRepoResponse {
        private String full_name;
        private String description;
        private String clone_url;
        private Integer stargazers_count;
        private String created_at;

        // Getter & Setter（Jackson需要）
        public String getFull_name() { return full_name; }
        public void setFull_name(String full_name) { this.full_name = full_name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public String getClone_url() { return clone_url; }
        public void setClone_url(String clone_url) { this.clone_url = clone_url; }
        public Integer getStargazers_count() { return stargazers_count; }
        public void setStargazers_count(Integer stargazers_count) { this.stargazers_count = stargazers_count; }
        public String getCreated_at() { return created_at; }
        public void setCreated_at(String created_at) { this.created_at = created_at; }
    }
}