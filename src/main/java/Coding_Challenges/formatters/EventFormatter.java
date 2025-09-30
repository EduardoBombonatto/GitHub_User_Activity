package Coding_Challenges.formatters;

import Coding_Challenges.models.GitHubEvent;

import java.util.Map;

public class EventFormatter {

    /**
     * Fromata um evento do GitHub em uma string legivel
     * @param event O evento a ser fornecido
     * @return String formatada ou null se tipo desconhecido
     */
    public static String format(GitHubEvent event) {
        String type = event.getType();
        String repoName = event.getRepo().getName();
        Map<String, Object> payload = event.getPayload();

        return switch (type) {
            case "PushEvent" -> formatPushEvent(repoName, payload);
            case "IssuesEvent" -> formatIssuesEvent(repoName, payload);
            case "WatchEvent" -> formatWatchEvent(repoName, payload);
            case "PullRequestEvent" -> formatPullRequestEvent(repoName, payload);
            case "CreateEvent" -> formatCreateEvent(repoName, payload);
            case "DeleteEvent" -> formatDeleteEvent(repoName, payload);
            case "ForkEvent" -> formatForkEvent(repoName, payload);
            case "IssueCommentEvent" -> formatIssueCommentEvent(repoName, payload);
            case "PullRequestReviewEvent" -> formatPullRequestReviewEvent(repoName, payload);
            case "PullRequestReviewCommentEvent" -> formatPullRequestReviewCommentEvent(repoName, payload);
            default -> null;
        };
    }

    private static String formatPushEvent(String repo, Map<String, Object> payload) {
        int commits = ((Number) payload.get("size")).intValue();
        String commitWord = commits == 1 ? "commit" : "commits";
        return String.format("Pushed %d %s to %s", commits, commitWord, repo);
    }

    private static String formatIssuesEvent(String repo, Map<String, Object> payload) {
        String action = (String) payload.get("action");

        return switch (action) {
            case "opened" -> String.format("Opened a new issue in %s", repo);
            case "closed" -> String.format("Closed an issue in %s", repo);
            case "reopened" -> String.format("Reopened an issue in %s", repo);
            default -> String.format("%s an issue in %s", action.toUpperCase(), repo);
        };
    }

    private static String formatWatchEvent(String repo, Map<String, Object> payload) {
        return String.format("Starred %s", repo);
    }

    private static String formatPullRequestEvent(String repo, Map<String, Object> payload) {
        String action = (String) payload.get("action");

        return switch (action) {
            case "opened" -> String.format("Opened a new pull request in %s", repo);
            case "closed" -> String.format("Closed a pull request in %s", repo);
            case "reopened" -> String.format("Reopened a pull request in %s", repo);
            default -> String.format("%s a pull request in %s", action.toUpperCase(), repo);
        };
    }

    private static String formatCreateEvent(String repo, Map<String, Object> payload) {
        String refType = (String) payload.get("ref_type");

        if ("repository".equals(refType)) {
            return String.format("Created repository %s", repo);
        } else if ("branch".equals(refType)) {
            String ref = (String) payload.get("ref");
            return String.format("Created branch %s in %s", ref, repo);
        } else if ("tag".equals(refType)) {
            String ref = (String) payload.get("ref");
            return String.format("Created tag %s in %s", ref, repo);
        }

        return String.format("Created %s in %s", refType, repo);
    }

    private static String formatDeleteEvent(String repo, Map<String, Object> payload) {
        String refType = (String) payload.get("ref_type");
        String ref = (String) payload.get("ref");
        return String.format("Deleted %s %s in %s", refType, ref, repo);
    }

    private static String formatForkEvent(String repo, Map<String, Object> payload) {
        return String.format("Forked %s", repo);
    }

    private static String formatIssueCommentEvent(String repo, Map<String, Object> payload) {
        String action = (String) payload.get("action");
        return String.format("%s a comment on an issue in %s", action.toUpperCase(), repo);
    }

    private static String formatPullRequestReviewEvent(String repo, Map<String, Object> payload) {
        return String.format("Reviewed a pull request in %s", repo);
    }

    private static String formatPullRequestReviewCommentEvent(String repo, Map<String, Object> payload) {
        return String.format("Commented on a pull request in %s", repo);
    }
}
