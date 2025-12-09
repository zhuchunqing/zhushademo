package com.example.demo.Test.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.Test.doman.RepoEntity;
import org.apache.ibatis.annotations.Param;

public interface RepoMapper extends BaseMapper<RepoEntity> {

    RepoEntity selectByOwnerAndRepoName(@Param("owner") String owner, @Param("repoName") String repoName);
}
