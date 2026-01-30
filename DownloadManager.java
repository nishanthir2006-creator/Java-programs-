Class Download extends Thread { 
    String file; 
    Download(String file) { 
        This.file = file; 
    } Public void run() { 
        For (int i = 1; i <= 5; i++) { 
            System.out.println(file + “ downloading... “ + (i * 20) + “%”); 
            Try { 
                Thread.sleep(500); 
            } catch (Exception e) {} 
        } 
        System.out.println(file + “ download completed”); 
    } 
} 
Public class DownloadManager { 
    Public static void main(String[] args) { 
        New Download(“File A”).start(); 
        New Download(“File B”).start(); 
        New Download(“File C”).start(); 
    } 
} 