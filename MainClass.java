package com.sarvagya.ipp.companies.solarwinds;

import com.sarvagya.ipp.companies.solarwinds.constants.*;
import com.sarvagya.ipp.companies.solarwinds.service.ExpenseService;
import com.sarvagya.ipp.companies.solarwinds.service.ExpenseTransitionService;
import com.sarvagya.ipp.companies.solarwinds.service.TransitionConditionService;

import java.util.Date;

public class MainClass {

    public static void main(String[] args) {
        ExpenseService expenseService = new ExpenseService();
        ExpenseTransitionService transitionService = expenseService.transitionService;
        TransitionConditionService conditionService = transitionService.conditionService;

        var con1 = conditionService.createCondition(null, ConditionNodeType.LEAF, null, ExpenseConditionType.APPROVAL, ConditionOperator.LESS_THAN, "100");
        var trs1 = transitionService.create(null, ExpenseState.CREATED, ApprovalLevel.NONE, con1.getId(), null, TransitionType.START);
        var trs2 = transitionService.create(ExpenseState.CREATED, ExpenseState.APPROVED, ApprovalLevel.MANAGER, con1.getId(), trs1.getId(), TransitionType.END);

        var exp1 = expenseService.create(1, 90, 1, ExpenseType.FOOD, new Date(), trs1.getId());

        expenseService.transition(exp1.getId(), ExpenseState.APPROVED);
    }



}
