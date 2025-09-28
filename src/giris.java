import java.util.Scanner;

public class giris {
	
	static boolean aktif = true;
	static int hakSayisi =3;

	
	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		
		if (aktif) {
			if (hakSayisi>0) {
				
				while (aktif) {
					
					System.out.println("Kullanıcı adınız : ");
					String username =scanner.nextLine();
					
					
					System.out.println("Şifreniz :");
					String password = scanner.nextLine();
					
					boolean sonuc  = login(username,password);
					if (sonuc) {
						System.out.println("Uygulamaya başarılı olarak giriş yaptınız!");
						break;
					}
					
				}
				if (aktif==false) {
					System.out.println("Giriş için hak sayınız dolmuştur. \n***********************************\nLütfen daha sonra tekrar deneyiniz...");
				}
				
			}
			else {
				System.out.println("Hak sayınız dolmuştur.Hesabınız bloke olmuştur!");
			}
		}
		else {
			System.out.println("Hesabınız aktif değildir.");
		}
		
		
	}
	public static boolean login(String username,String password) {
		if (username.equals("emre") && password.equals("123"))
		{
		return true;
		}
		else {
			hakSayisi--;
			System.out.println("Kullanıcı adı veya şifreniz yanlıştır!");
			if (hakSayisi == 0) {
				aktif = false ;
			}
			return false;
		}
		
	}

}
