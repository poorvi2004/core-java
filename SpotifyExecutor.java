class SpotifyExecutor{
 public static void main(String[] a){
  Spotify ref =new Spotify();
  boolean added;
  added = ref.addArtist("Arijit");
  System.out.println(added);
  added = ref.addArtist("Neha");
  System.out.println(added);
  added = ref.addArtist("Shreya");
  System.out.println(added);
  added = ref.addArtist("Sid");
  System.out.println(added);
  added = ref.addArtist("YoYo");
  System.out.println(added);
  added = ref.addArtist("Anirudh");
  System.out.println(added);
  added = ref.addArtist("DSP");
  System.out.println(added);
  added = ref.addArtist("Rahman");
  System.out.println(added);
  added = ref.addArtist("Sonu");
  System.out.println(added);
  added = ref.addArtist("KK");
  System.out.println(added);
  ref.getArtist();
  boolean updated = ref.updateArtist("Arijit", "Arijit Singh");
  System.out.println(updated + " Is Updated");
  ref.getArtist();
  System.out.println(ref.deleteArtist("YoYo"));
  System.out.println(ref.deleteArtist("InvalidArtist"));
  ref.getArtist();
 }
}