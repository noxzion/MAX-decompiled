package defpackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class ng5 extends js {
    public static boolean J(File file) {
        lf5 lf5Var = new lf5(new nf5(file));
        while (true) {
            boolean z = true;
            while (lf5Var.hasNext()) {
                File file2 = (File) lf5Var.next();
                if (!file2.delete() && file2.exists()) {
                    z = false;
                } else {
                    if (z) {
                        break;
                    }
                    z = false;
                }
            }
            return z;
        }
    }

    public static byte[] K(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    p55 p55Var = new p55(8193);
                    p55Var.write(i5);
                    oyb.p(fileInputStream, p55Var, 8192);
                    int size = p55Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrM = p55Var.m();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    System.arraycopy(bArrM, 0, bArrCopyOf, i, p55Var.size());
                }
            }
            urd.l(fileInputStream, null);
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                urd.l(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static ArrayList L(File file) {
        Charset charset = e22.a;
        ArrayList arrayList = new ArrayList();
        c0 c0Var = new c0(1, arrayList);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            Iterator it = new le3(new es(4, bufferedReader)).iterator();
            while (it.hasNext()) {
                c0Var.invoke(it.next());
            }
            urd.l(bufferedReader, null);
            return arrayList;
        } finally {
        }
    }

    public static String M(File file) {
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), e22.a);
        try {
            String strS = n1g.S(inputStreamReader);
            urd.l(inputStreamReader, null);
            return strS;
        } finally {
        }
    }

    public static File N(File file, String str) {
        int length;
        File file2;
        int iZ;
        File file3 = new File(str);
        String path = file3.getPath();
        char c = File.separatorChar;
        int iZ2 = h0e.Z(path, c, 0, false, 4);
        if (iZ2 != 0) {
            length = (iZ2 <= 0 || path.charAt(iZ2 + (-1)) != ':') ? (iZ2 == -1 && h0e.T(path, ':')) ? path.length() : 0 : iZ2 + 1;
        } else if (path.length() <= 1 || path.charAt(1) != c || (iZ = h0e.Z(path, c, 2, false, 4)) < 0) {
            length = 1;
        } else {
            int iZ3 = h0e.Z(path, c, iZ + 1, false, 4);
            length = iZ3 >= 0 ? iZ3 + 1 : path.length();
        }
        if (length > 0) {
            return file3;
        }
        String string = file.toString();
        if ((string.length() == 0) || h0e.T(string, c)) {
            file2 = new File(string + file3);
        } else {
            file2 = new File(string + c + file3);
        }
        return file2;
    }

    public static void O(File file, String str) {
        Charset charset = e22.a;
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            P(fileOutputStream, str, charset);
            urd.l(fileOutputStream, null);
        } finally {
        }
    }

    public static final void P(FileOutputStream fileOutputStream, String str, Charset charset) throws IOException {
        if (str.length() < 16384) {
            fileOutputStream.write(str.getBytes(charset));
            return;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192 * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            str.getChars(i, i3, charBufferAllocate.array(), i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, i3 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.".toString());
            }
            fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferAllocate.clear();
            i = i3;
        }
    }
}
