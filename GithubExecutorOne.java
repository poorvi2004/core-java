class GithubExecutorOne {
    public static void main(String[] args) {

        Github g = new Github();
        g.githubId = 1;
        g.username = "Poorvi";

        Repository r = new Repository();
        r.repoName = "JavaProject";
        r.language = "Java";

        g.createRepository(r);
        g.getGithubDetails();
    }
}