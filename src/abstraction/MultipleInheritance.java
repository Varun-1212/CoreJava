package abstraction;
interface MusicPlayer
{
	void playingMusic();
}

interface VideoPlayer
{
	void playingVideo();
}

class Mobile implements MusicPlayer,VideoPlayer
{

	@Override
	public void playingVideo() {
	
		System.out.println("Playing Ipl");
	}

	@Override
	public void playingMusic() {
		System.out.println("Apudo Ipudo...");
	}
	
}
public class MultipleInheritance {
	public static void main(String[] args) {
		MusicPlayer m=new Mobile();
		VideoPlayer v=new Mobile();
		m.playingMusic();
		v.playingVideo();
		
	}
}
