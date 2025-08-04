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
public final class kc implements qz3 {
    public final qz3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream o;

    public kc(qz3 qz3Var, byte[] bArr, byte[] bArr2) {
        this.a = qz3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                tz3 tz3Var = new tz3(this.a, yz3Var);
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

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.a.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.qz3
    public final void close() {
        if (this.o != null) {
            this.o = null;
            this.a.close();
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        this.o.getClass();
        int i3 = this.o.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }
}
