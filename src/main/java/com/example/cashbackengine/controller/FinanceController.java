package com.example.cashbackengine.controller;

import com.example.cashbackengine.dto.PurchaseForm;
import com.example.cashbackengine.model.CategoryType;
import com.example.cashbackengine.service.FinanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class FinanceController {

    private final FinanceService financeService;

    @GetMapping("/")
    public String index(Model model) {
        if (!model.containsAttribute("purchaseForm")) {
            model.addAttribute("purchaseForm", new PurchaseForm());
        }
        model.addAttribute("categories", CategoryType.values());
        model.addAttribute("accounts", financeService.getAllAccounts());
        model.addAttribute("transactions", financeService.getRecentTransactions());
        return "index";
    }

    @PostMapping("/purchase")
    public String purchase(@Valid @ModelAttribute("purchaseForm") PurchaseForm form,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.purchaseForm", bindingResult);
            redirectAttributes.addFlashAttribute("purchaseForm", form);
            redirectAttributes.addFlashAttribute("error", "Проверьте введенные данные");
            return "redirect:/";
        }

        try {
            financeService.makePurchase(form.getAccountId(), form.getAmount(), form.getCategory());
            redirectAttributes.addFlashAttribute("success", "Покупка сохранена, кэшбэк начислен");
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("purchaseForm", form);
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/";
    }
}

