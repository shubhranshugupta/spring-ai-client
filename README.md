# spring-ai-client
This module provides the MCP Client and also the Chat client using Spring AI. The module also exposes a REST endpoint to interact with the chat client.

## Features
- Rest endpoint exposed using Swagger UI to interact with the chat client.
- LLM Memory support using Spring AI memory abstractions.
- Integration with MCP server using Spring AI MCP client.
- Sample prompt templates and conversation examples.

## Example workflow:
  1. User provides a geospatial problem statement.
  2. Spring AI app sends it to LLM.
  3. LLM returns actions (e.g., buffer, intersect, fix).
  4. Spring AI app calls MCP endpoints to execute actions and sends results back to LLM.
  5. LLM iterates until the problem is solved.
  6. Final result is presented to the user.

## Running the Server
```
mvn spring-boot:run
```