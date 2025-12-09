package com.example.demo.Test.Services;

import com.example.demo.Test.client.GithubApiClient;
import com.example.demo.Test.doman.RepoDto;
import com.example.demo.Test.doman.RepoEntity;
import com.example.demo.Test.mapper.RepoMapper;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

public class RepoService {

    @Resource
    private RepoMapper repoMapper; // MyBatis-Plus Mapper
    @Resource
    private GithubApiClient githubApiClient;

    @Transactional(readOnly = false)
    public RepoDto getRepoDetails(String owner, String repoName) {
        RepoEntity cachedRepo = repoMapper.selectByOwnerAndRepoName(owner, repoName);

        if (cachedRepo != null) {
            // 缓存命中：转换为DTO返回
            return new RepoDto(
                    cachedRepo.getFullName(),
                    cachedRepo.getDescription(),
                    cachedRepo.getCloneUrl(),
                    cachedRepo.getStars(),
                    cachedRepo.getCreatedAt()
            );
        }

        RepoDto githubRepo = githubApiClient.fetchRepoFromGithub(owner, repoName);

        RepoEntity newRepoEntity = new RepoEntity(
                null, // 主键自增，无需设置
                owner,
                repoName,
                githubRepo.getFullName(),
                githubRepo.getDescription(),
                githubRepo.getCloneUrl(),
                githubRepo.getStars(),
                githubRepo.getCreatedAt()
        );
        repoMapper.insert(newRepoEntity); // MyBatis-Plus 插入方法

        return githubRepo;
    }
}
