import java.io.*;
import java.net.*;
public class MyClient
{
public static void main(String args[])
{
try
{
Socket s=new Socket("localhost",6666);
DataOutputStream dos=new DataOutputStream(s.getOutputStream());
dos.writeUTF("HELLO WORLD");
dos.flush();
dos.close();
}
catch(Exception e)
{
System.out.println(e);
}
}
}