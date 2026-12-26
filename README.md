![Research Assistant — Spring AI   /   Gemini   /   Chrome](docs/banner.svg)

<p align="center">
  <a href="#how-it-works">How it works</a> &nbsp; · &nbsp; <a href="#run-locally"><strong>Run locally</strong></a> &nbsp; · &nbsp; <a href="#try-it">Try it</a> &nbsp; · &nbsp; <a href="https://github.com/mrjashwanthreddy">Developer profile ↗</a>
</p>

Select a paragraph in Chrome and summarize it without leaving the page. The same API can suggest related reading, so you can compare two ways of exploring one passage.

## How it works

The [Chrome side panel](research-assistant-extention/sidepanel.js) sends selected text to the [controller](src/main/java/com/research/assistant/controller/ResearchController.java). The [research service](src/main/java/com/research/assistant/service/ResearchService.java) chooses a prompt based on the operation.

| Operation | Available through | Expected response |
| --- | --- | --- |
| `summarize` | Chrome and API | A short summary in a few sentences |
| `suggest` | API | Related topics and further reading grouped under headings |

```mermaid
flowchart LR
  A["Chrome selection"] -->|POST| B["Spring Boot"]
  B --> C["Spring AI"]
  C <-->|Prompt and response| D["Gemini"]
  B -->|Text| E["Side panel"]
```

## Run locally

Use **JDK 21** and a Gemini API key. Set `GEMINI_KEY` privately in the backend process environment. Keep it out of source files, browser code and screenshots. From the repository root, run the Maven wrapper in PowerShell.

```powershell
if (-not $env:GEMINI_KEY) { throw "Set GEMINI_KEY in this session first." }
.\mvnw.cmd spring-boot:run
```

On macOS or Linux use `sh mvnw spring-boot:run` after setting the same variable. The extension expects **localhost:8080**. Stop other services using that port before starting this one.

> [!NOTE]
> Selected text is sent to Gemini through the backend. Use synthetic examples and check provider usage limits. Check suggested references against original sources.

## Try it

Test `POST /api/research/process` in a second PowerShell window before installing the extension.

```powershell
$body = @{
    content = "An idempotency key lets a service recognize a retried request. The service can return the first result instead of creating a duplicate order."
    operation = "summarize"
} | ConvertTo-Json

Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/research/process" -ContentType "application/json" -Body $body
```

Expect a plain-text summary. Change `operation` to `suggest` and rerun the block. The [request model](src/main/java/com/research/assistant/dto/ResearchRequest.java) uses lowercase operation names in the service switch.

### Chrome extension

1. Open `chrome://extensions` and enable **Developer mode**.
2. Choose **Load unpacked** and select [`research-assistant-extention`](research-assistant-extention) from your clone. The spelling matches the repository.
3. Open a regular web page, select a paragraph, open the extension side panel and choose **Summarize**.

**If the API works but the extension does not**, check [the manifest](research-assistant-extention/manifest.json), reload the extension and refresh the page. Browser-internal pages restrict extension scripts. Try a normal article with text selected. If the API itself fails, check the backend environment, model access and quota.

---

**[Jashwanth Reddy Karumudi](https://github.com/mrjashwanthreddy)** &nbsp; · &nbsp; [LinkedIn](https://www.linkedin.com/in/jashwanth-java-developer/) &nbsp; · &nbsp; Next project → [Email Writer](https://github.com/mrjashwanthreddy/email-writer)
