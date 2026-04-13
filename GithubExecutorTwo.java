class GithubExecutorTwo {
    public static void main(String[] args) {

        Repository r = new Repository();
        Github g = new Github(1, "Poorvi", r);

        r.repoName = "JavaProject";
        r.language = "Java";

        g.createRepository(r);
        g.getGithubDetails();
    }
}