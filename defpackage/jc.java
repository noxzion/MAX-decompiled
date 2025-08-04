package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class jc implements oz3 {
    public final oz3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream o;

    public jc(oz3 oz3Var, byte[] bArr, byte[] bArr2) {
        this.a = oz3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                tz3 tz3Var = new tz3(this.a, xz3Var);
                this.o = new CipherInputStream(tz3Var, cipher);
                tz3Var.m();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
        bqeVar.getClass();
        this.a.O(bqeVar);
    }

    @Override // defpackage.oz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.oz3
    public final void close() {
        if (this.o != null) {
            this.o = null;
            this.a.close();
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.o.getClass();
        int i3 = this.o.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
