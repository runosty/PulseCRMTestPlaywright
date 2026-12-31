package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Locale;
import java.util.regex.Pattern;

public class PipelinePage extends BasePage {

    public enum Stage {
        NEW,
        QUALIFIED,
        PROPOSAL,
        WON
    }

    private final Locator pipelineTab;
    private final Locator totalPipelineValue;
    private final Locator closedWonValue;
    private final Locator activeDealsCount;
    private final Locator dealCards;

    public PipelinePage(Page page) {
        super(page);
        this.pipelineTab = page.getByTestId("tab-pipeline");
        this.totalPipelineValue = page.locator("div.rounded-2xl")
                .filter(new Locator.FilterOptions().setHasText("Total Pipeline"))
                .locator("div.text-2xl");
        this.closedWonValue = page.locator("div.rounded-2xl")
                .filter(new Locator.FilterOptions().setHasText("Closed Won"))
                .locator("div.text-2xl");
        this.activeDealsCount = page.locator("div.rounded-2xl")
                .filter(new Locator.FilterOptions().setHasText("Active Deals"))
                .locator("div.text-2xl");
        this.dealCards = page.locator("div.rounded-xl");
    }

    public void openPipeline() {
        pipelineTab.click();
        dealCards.first().waitFor();
    }

    public Locator getStageColumn(Stage stage) {
        return page.getByTestId("stage-col-" + stage.name());
    }

    public Locator getStageSum(Stage stage) {
        return page.getByTestId("stage-sum-" + stage.name());
    }

    public Locator getDealCard(String dealTitle) {
        return dealCards
                .filter(new Locator.FilterOptions().setHasText(dealTitle))
                .first();
    }

    public Locator getDealInStage(Stage stage, String dealTitle) {
        return getStageColumn(stage)
                .locator("div.rounded-xl")
                .filter(new Locator.FilterOptions().setHasText(dealTitle));
    }

    public Locator getTotalPipelineValue() {
        return totalPipelineValue;
    }

    public Locator getClosedWonValue() {
        return closedWonValue;
    }

    public Locator getActiveDealsCount() {
        return activeDealsCount;
    }

    public Stage getDealStage(String dealTitle) {
        String currentStage = getDealCard(dealTitle).locator("select").inputValue();
        return Stage.valueOf(currentStage);
    }

    public void changeDealStage(String dealTitle, Stage targetStage) {
        if (getDealStage(dealTitle) == targetStage) {
            return;
        }
        page.waitForResponse(
                response -> response.url().contains("/api/sandbox/pulse-crm/deals")
                        && "PATCH".equals(response.request().method())
                        && response.status() == 200,
                () -> getDealCard(dealTitle).locator("select").selectOption(targetStage.name())
        );
    }

    public int getDealAmount(String dealTitle) {
        String amountText = getDealCard(dealTitle).locator("span.text-emerald-600").innerText();
        return parseCurrency(amountText);
    }

    public int getStageSumAmount(Stage stage) {
        return parseCurrency(getStageSum(stage).innerText());
    }

    public int getTotalPipelineAmount() {
        return parseCurrency(totalPipelineValue.innerText());
    }

    public int getClosedWonAmount() {
        return parseCurrency(closedWonValue.innerText());
    }

    public int getSumOfAllStages() {
        int total = 0;
        for (Stage stage : Stage.values()) {
            total += getStageSumAmount(stage);
        }
        return total;
    }

    public static int parseCurrency(String amountText) {
        String normalized = amountText.replaceAll("[^0-9-]", "");
        return Integer.parseInt(normalized);
    }

    public static Pattern currencyPattern(int amount) {
        String formatted = String.format(Locale.US, "%,d", amount);
        String regexDigits = formatted.replace(",", "[\\s,\\u00A0\\u202F.]?");
        return Pattern.compile("^\\$" + regexDigits + "$");
    }
}
