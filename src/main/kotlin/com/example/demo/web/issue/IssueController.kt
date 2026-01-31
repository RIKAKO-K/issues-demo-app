package com.example.demo.web.issue

import com.example.demo.domain.issue.IssueEntity
import com.example.demo.domain.issue.IssueService
import org.springframework.boot.context.properties.bind.BindResult
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.validation.BindingResult
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/issues")
class IssueController(private val issueService: IssueService) {

    // GET /issues
    @GetMapping
    fun showList(model: Model): String{

        // サービス呼び出し
        val issueList = issueService.findAll()

        // タイムリーフに渡したいオブジェクト
        model.addAttribute("issueList", issueList)
        return "issues/list"
    }

    // GET /issues/creationForm
    @GetMapping("/creationForm")
    fun showCreationForm(@ModelAttribute issueForm: IssueForm): String{
        return "issues/creationForm"
    }

    // POST /issues
    @PostMapping
    fun create(@Validated form: IssueForm, bindingResult: BindingResult, model: Model): String{

        // バリデーションチェックNGの場合
        if(bindingResult.hasErrors()){
            return showCreationForm(form)
        }

        // 画面入力された内容をEntityに変換
        val entity = IssueEntity(
            summary = form.summary ?: "",
            description = form.description ?: ""
        )

        // サービス呼び出し
        issueService.create(entity)

        return "redirect:/issues"
    }

    //GET localhost:8080/issues/1
    @GetMapping("/{issueId}")
    fun showDetail(@PathVariable issueId: Long, model: Model): String{

        model.addAttribute("issue", issueService.findById(issueId))
        return "issues/detail"
    }
}