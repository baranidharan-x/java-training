interface camera
{
    void clickphoto();
}
interface musicplayer
{
    void playmusic();
}
class phone implements camera,musicplayer
{
    public void clickphoto()
    {
        System.out.println("photo clicked");
    }
    public void playmusic()
    {
        System.out.println("music played");
    }
}
public class smartphone {
    public static void main(String[] args)
    {
        phone p=new phone();
        p.playmusic();
        p.clickphoto();

    }
    
}
