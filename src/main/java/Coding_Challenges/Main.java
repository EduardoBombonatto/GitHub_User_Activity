package Coding_Challenges;

import Coding_Challenges.models.GitHubEvent;
import Coding_Challenges.services.GitHubService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        GitHubService service = new GitHubService();
        List<GitHubEvent> events = service.getUsersEvents("EduardoBombonatto");

        for (GitHubEvent event : events) {
            System.out.println(event.getType() + " - " + event.getRepo().getName());
        }
    }
}