package com.lgvt.ballot_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "voting-service")
public interface ElectionClient {
  @GetMapping("/api/voting/exists/{id}")
  boolean isElectionExists(@PathVariable("id") int id);
}
