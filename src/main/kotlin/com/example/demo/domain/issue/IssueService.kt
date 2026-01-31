package com.example.demo.domain.issue

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class IssueService(private val issueMapper: IssueMapper) {

    fun findAll() : List<IssueEntity>{
        return issueMapper.findAll()
    }

    fun findById(issueId: Long): IssueEntity? {
        return issueMapper.findById(issueId)
    }

    @Transactional
    fun create(issue: IssueEntity) {
        issueMapper.insert(issue)
    }
}