package org.questions.controllers;

import org.questions.model.components.QuestionsCMSComponentModel;
import de.hybris.platform.addonsupport.controllers.cms.AbstractCMSAddOnComponentController;
import de.hybris.platform.commercefacades.product.data.ProductData;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.servlet.http.HttpServletRequest;

@Controller("QuestionsCMSComponentController")
@RequestMapping("/view/QuestionsCMSComponentController")
public class QuestionsCMSComponentController extends AbstractCMSAddOnComponentController<QuestionsCMSComponentModel> {

    private static final String PRODUCT = "product";
    private static final String QUESTIONS = "questions";
    private static final String NUMBER_OF_QUESTIONS_TO_SHOW = "numberOfQuestionsToShow";
    private static final String FONT_SIZE = "fontSize";

    @Override
    protected void fillModel(HttpServletRequest request, Model model, QuestionsCMSComponentModel component) {
        ProductData productData = (ProductData) request.getAttribute(PRODUCT);
        Integer numberOfQuestionsToShow = component.getNumberOfQuestionsToShow();
        if (productData != null) {
            model.addAttribute(QUESTIONS, productData.getQuestions().stream().limit(numberOfQuestionsToShow).toList());
        }
        model.addAttribute(NUMBER_OF_QUESTIONS_TO_SHOW, numberOfQuestionsToShow);
        model.addAttribute(FONT_SIZE, component.getFont());
    }

    @Override
    protected String getView(final QuestionsCMSComponentModel component) {
        return "addon:/questions/cms/questionscmscomponent";
    }
}