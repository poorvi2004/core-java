class Github {

    int githubId;
    String username;
    Repository repo;

    Github() {}

    Github(int githubId, String username, Repository repo) {
        this.githubId = githubId;
        this.username = username;
        this.repo = repo;
    }

    public void getGithubDetails() {
        System.out.println("Github Id: " + githubId);
        System.out.println("Username: " + username);
        repo.getRepoDetails();
    }

    public boolean createRepository(Repository repo) {
        this.repo = repo;
        return true;
    }
}