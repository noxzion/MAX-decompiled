package net.jpountz.lz4;

import defpackage.bg9;
import defpackage.us8;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
enum LZ4JNI {
    ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v4 */
    static {
        File fileCreateTempFile = ".";
        synchronized (bg9.class) {
            if (!bg9.a) {
                bg9.a();
                try {
                    System.loadLibrary("lz4-java");
                    bg9.a = true;
                } catch (UnsatisfiedLinkError unused) {
                    String strC = bg9.c();
                    InputStream resourceAsStream = bg9.class.getResourceAsStream(strC);
                    if (resourceAsStream == null) {
                        throw new UnsupportedOperationException("Unsupported OS/arch, cannot find " + strC + ". Please try building from source.");
                    }
                    File file = null;
                    try {
                        try {
                            fileCreateTempFile = File.createTempFile("liblz4-java-", "." + us8.d(bg9.b()) + ".lck");
                            try {
                                File file2 = new File(fileCreateTempFile.getAbsolutePath().replaceFirst(".lck$", ""));
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int i = resourceAsStream.read(bArr);
                                            if (i == -1) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr, 0, i);
                                            }
                                        }
                                        fileOutputStream.close();
                                        System.load(file2.getAbsolutePath());
                                        bg9.a = true;
                                        file2.deleteOnExit();
                                        fileCreateTempFile.deleteOnExit();
                                    } finally {
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    throw new ExceptionInInitializerError("Cannot unpack liblz4-java: " + e);
                                } catch (Throwable th) {
                                    th = th;
                                    file = file2;
                                    if (bg9.a) {
                                        file.deleteOnExit();
                                        fileCreateTempFile.deleteOnExit();
                                    } else {
                                        if (file != null && file.exists() && !file.delete()) {
                                            throw new ExceptionInInitializerError("Cannot unpack liblz4-java / cannot delete a temporary native library " + file);
                                        }
                                        if (fileCreateTempFile != 0 && fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                                            throw new ExceptionInInitializerError("Cannot unpack liblz4-java / cannot delete a temporary lock file " + fileCreateTempFile);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e2) {
                                e = e2;
                            }
                        } catch (IOException e3) {
                            e = e3;
                        } catch (Throwable th2) {
                            th = th2;
                            fileCreateTempFile = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        init();
    }

    public static native int LZ4_compressBound(int i);

    public static native int LZ4_compressHC(byte[] bArr, ByteBuffer byteBuffer, int i, int i2, byte[] bArr2, ByteBuffer byteBuffer2, int i3, int i4, int i5);

    public static native int LZ4_compress_limitedOutput(byte[] bArr, ByteBuffer byteBuffer, int i, int i2, byte[] bArr2, ByteBuffer byteBuffer2, int i3, int i4);

    public static native int LZ4_decompress_fast(byte[] bArr, ByteBuffer byteBuffer, int i, byte[] bArr2, ByteBuffer byteBuffer2, int i2, int i3);

    public static native int LZ4_decompress_safe(byte[] bArr, ByteBuffer byteBuffer, int i, int i2, byte[] bArr2, ByteBuffer byteBuffer2, int i3, int i4);

    public static native void init();
}
