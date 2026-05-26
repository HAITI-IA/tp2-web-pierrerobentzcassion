package ht.fds.mbds.pierrerobentzcassion.tp2.llm;

import dev.langchain4j.service.Result;

public interface Assistant {
    Result<String> chat(String prompt);
}