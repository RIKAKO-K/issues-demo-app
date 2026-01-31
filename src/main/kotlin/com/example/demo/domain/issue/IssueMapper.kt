package com.example.demo.domain.issue

import org.apache.ibatis.annotations.Mapper

@Mapper
interface IssueMapper {
    fun findAll(): List<IssueEntity>
    fun findById(issueId: Long): IssueEntity?
    fun insert(issue: IssueEntity)
}
