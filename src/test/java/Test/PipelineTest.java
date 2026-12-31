package Test;

import Page.LoginPage;
import Page.PipelinePage;
import Page.PipelinePage.Stage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PipelineTest extends BaseTest {

    private static final String DEAL_TITLE = "Nordic Team Rollout";

    @Test(description = "Change deal stage (NEW -> QUALIFIED) and verify stage and pipeline sums")
    public void testChangeDealStageAndVerifyPipelineSums() {
        LoginPage loginPage = new LoginPage(page, baseUrl);
        loginPage.loginToApplication("manager@pulsecrm.test", "Pulse123!");
        loginPage.waitForSuccessfulLogin();

        PipelinePage pipelinePage = new PipelinePage(page);
        pipelinePage.openPipeline();

        Stage initialStage = pipelinePage.getDealStage(DEAL_TITLE);
        Stage targetStage = (initialStage == Stage.QUALIFIED) ? Stage.PROPOSAL : Stage.QUALIFIED;

        int dealAmount = pipelinePage.getDealAmount(DEAL_TITLE);
        int sourceSumBefore = pipelinePage.getStageSumAmount(initialStage);
        int targetSumBefore = pipelinePage.getStageSumAmount(targetStage);
        int totalPipelineBefore = pipelinePage.getTotalPipelineAmount();
        int closedWonBefore = pipelinePage.getClosedWonAmount();

        Assert.assertEquals(
                pipelinePage.getSumOfAllStages(),
                totalPipelineBefore,
                "Initial sum of all stage columns should match Total Pipeline"
        );

        try {
            pipelinePage.changeDealStage(DEAL_TITLE, targetStage);

            assertThat(pipelinePage.getDealInStage(targetStage, DEAL_TITLE)).isVisible();
            assertThat(pipelinePage.getDealInStage(initialStage, DEAL_TITLE)).isHidden();

            assertThat(pipelinePage.getStageSum(initialStage))
                    .hasText(PipelinePage.currencyPattern(sourceSumBefore - dealAmount));
            assertThat(pipelinePage.getStageSum(targetStage))
                    .hasText(PipelinePage.currencyPattern(targetSumBefore + dealAmount));
            assertThat(pipelinePage.getTotalPipelineValue())
                    .hasText(PipelinePage.currencyPattern(totalPipelineBefore));
            assertThat(pipelinePage.getClosedWonValue())
                    .hasText(PipelinePage.currencyPattern(closedWonBefore));

            Assert.assertEquals(
                    pipelinePage.getSumOfAllStages(),
                    pipelinePage.getTotalPipelineAmount(),
                    "Recalculated sum of all stage columns should match Total Pipeline"
            );
        } finally {
            pipelinePage.changeDealStage(DEAL_TITLE, initialStage);
            assertThat(pipelinePage.getDealInStage(initialStage, DEAL_TITLE)).isVisible();
        }
    }

    @Test(description = "Move deal to WON stage and verify Closed Won and Total Pipeline sums")
    public void testMoveDealToWonAndVerifyClosedWonSum() {
        LoginPage loginPage = new LoginPage(page, baseUrl);
        loginPage.loginToApplication("manager@pulsecrm.test", "Pulse123!");
        loginPage.waitForSuccessfulLogin();

        PipelinePage pipelinePage = new PipelinePage(page);
        pipelinePage.openPipeline();

        if (pipelinePage.getDealStage(DEAL_TITLE) == Stage.WON) {
            pipelinePage.changeDealStage(DEAL_TITLE, Stage.NEW);
            assertThat(pipelinePage.getDealInStage(Stage.NEW, DEAL_TITLE)).isVisible();
        }

        Stage initialStage = pipelinePage.getDealStage(DEAL_TITLE);
        int dealAmount = pipelinePage.getDealAmount(DEAL_TITLE);
        int sourceSumBefore = pipelinePage.getStageSumAmount(initialStage);
        int wonSumBefore = pipelinePage.getStageSumAmount(Stage.WON);
        int totalPipelineBefore = pipelinePage.getTotalPipelineAmount();
        int closedWonBefore = pipelinePage.getClosedWonAmount();

        try {
            pipelinePage.changeDealStage(DEAL_TITLE, Stage.WON);

            assertThat(pipelinePage.getDealInStage(Stage.WON, DEAL_TITLE)).isVisible();
            assertThat(pipelinePage.getDealInStage(initialStage, DEAL_TITLE)).isHidden();

            assertThat(pipelinePage.getStageSum(initialStage))
                    .hasText(PipelinePage.currencyPattern(sourceSumBefore - dealAmount));
            assertThat(pipelinePage.getStageSum(Stage.WON))
                    .hasText(PipelinePage.currencyPattern(wonSumBefore + dealAmount));
            assertThat(pipelinePage.getClosedWonValue())
                    .hasText(PipelinePage.currencyPattern(closedWonBefore + dealAmount));
            assertThat(pipelinePage.getTotalPipelineValue())
                    .hasText(PipelinePage.currencyPattern(totalPipelineBefore));

            Assert.assertEquals(
                    pipelinePage.getSumOfAllStages(),
                    pipelinePage.getTotalPipelineAmount(),
                    "Sum of all stage columns should still match Total Pipeline after moving to WON"
            );
        } finally {
            pipelinePage.changeDealStage(DEAL_TITLE, initialStage);
            assertThat(pipelinePage.getDealInStage(initialStage, DEAL_TITLE)).isVisible();
        }
    }
}
