package defpackage;

import android.net.Uri;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Pair;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import one.me.sdk.media.transformer.impl.MediaInfoRetriever$InvalidMediaException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class wjf implements i75 {
    public Object X;
    public final Object a;
    public boolean b;
    public final Object c;
    public final Object o;

    public wjf(oz2 oz2Var, j8e j8eVar, ul7 ul7Var, oj1 oj1Var, boolean z) {
        this.a = oz2Var;
        this.c = j8eVar;
        this.o = ul7Var;
        this.X = oj1Var;
        this.b = z;
    }

    public static String a(wjf wjfVar, String str) throws InvalidKeyException, InvalidAlgorithmParameterException {
        wjfVar.getClass();
        byte[] bArrDecode = Base64.decode(str, 0);
        wjfVar.d().init(2, wjfVar.e(), new IvParameterSpec(cs.T(0, bArrDecode, wjfVar.d().getBlockSize())));
        return new String(wjfVar.d().doFinal(cs.T(wjfVar.d().getBlockSize(), bArrDecode, bArrDecode.length)), e22.a);
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public bpe mo130B(int i, int i2) {
        n58 n58Var = new n58();
        if (i2 == 1) {
            ((ArrayList) this.c).add(n58Var);
        } else if (i2 != 2) {
            ((ArrayList) this.o).add(n58Var);
        } else {
            ((ArrayList) this.a).add(n58Var);
        }
        return n58Var;
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
        this.X = vtcVar;
    }

    public String b(String str) {
        d().init(1, e());
        byte[] bArrDoFinal = d().doFinal(str.getBytes(e22.a));
        byte[] iv = d().getIV();
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        return Base64.encodeToString(bArr, 0);
    }

    public void c() {
        ((xwb) this.o).log("Condition", "Condition # " + ((String) this.a) + " - 🔥 " + ((AtomicLong) this.X).incrementAndGet());
        synchronized (this) {
            try {
                if (this.b) {
                    throw new IllegalStateException("Is already fired");
                }
                this.b = true;
                Iterator it = ((ArrayList) this.c).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    ((xwb) this.o).log("Condition", "Condition # " + ((String) this.a) + " - executing from queue " + ((String) pair.first) + " " + ((AtomicLong) this.X).incrementAndGet());
                    ((Runnable) pair.second).run();
                }
                ((ArrayList) this.c).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Cipher d() {
        return (Cipher) ((r7e) this.X).getValue();
    }

    public SecretKey e() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException {
        SecretKey secretKey;
        KeyStore keyStore = (KeyStore) ((r7e) this.o).getValue();
        String str = (String) this.a;
        KeyStore.Entry entry = keyStore.getEntry(str, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null && (secretKey = secretKeyEntry.getSecretKey()) != null) {
            return secretKey;
        }
        KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding");
        if (this.b) {
            encryptionPaddings.setUserAuthenticationRequired(true);
            if (Build.VERSION.SDK_INT >= 30) {
                encryptionPaddings.setUserAuthenticationParameters(120, 2);
            }
        } else {
            encryptionPaddings.setUserAuthenticationRequired(false);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = encryptionPaddings.setRandomizedEncryptionRequired(true).build();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(keyGenParameterSpecBuild);
        return keyGenerator.generateKey();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjf.f(org.json.JSONObject):void");
    }

    public void g(JSONObject jSONObject) {
        z2d z2dVarA;
        if (this.b) {
            oz2 oz2Var = (oz2) this.a;
            oz2Var.getClass();
            try {
                z2dVarA = oz2Var.a(jSONObject);
            } catch (JSONException e) {
                ((xwb) oz2Var.b).logException("SessionRoomParser", "Can't parse room update notification", e);
                z2dVarA = null;
            }
            if (z2dVarA == null) {
                return;
            }
            ((oj1) this.X).d(z2dVarA);
        }
    }

    public void h(JSONObject jSONObject) {
        za6 za6VarD;
        if (this.b) {
            oz2 oz2Var = (oz2) this.a;
            oz2Var.getClass();
            try {
                za6VarD = oz2Var.d(jSONObject);
            } catch (JSONException e) {
                ((xwb) oz2Var.b).logException("SessionRoomParser", "Can't parse rooms update notification", e);
                za6VarD = null;
            }
            if (za6VarD == null) {
                return;
            }
            oj1 oj1Var = (oj1) this.X;
            oj1Var.getClass();
            Iterator it = ((List) za6VarD.a).iterator();
            while (it.hasNext()) {
                oj1Var.d((z2d) it.next());
            }
        }
    }

    public stf i(String str) {
        d().init(1, e());
        return new stf(d());
    }

    @Override // defpackage.i75
    public void w() {
        this.b = true;
    }

    public wjf(String str, xwb xwbVar) {
        this.b = false;
        this.c = new ArrayList();
        this.X = new AtomicLong();
        this.a = str;
        this.o = xwbVar;
    }

    public wjf(String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = wjf.class.getName();
        this.o = new r7e(new vif(2));
        this.X = new r7e(new vif(3));
    }

    public wjf(m58 m58Var) {
        this.a = new ArrayList();
        this.c = new ArrayList();
        this.o = new ArrayList();
        m58Var.S(this);
        le4 le4Var = new le4();
        while (true) {
            l58 l58Var = m58Var.b;
            r74 r74Var = l58Var.b;
            if (r74Var != null) {
                int iG = m58Var.a.g(r74Var, le4Var);
                boolean z = this.b;
                if (z && ((vtc) this.X) != null) {
                    return;
                }
                if (iG == 1) {
                    long j = le4Var.a;
                    Uri uri = l58Var.a.getUri();
                    if (uri != null) {
                        l58Var.close();
                        l58Var.G(new yz3(uri, 0L, 1, null, Collections.emptyMap(), j, -1L, null, 0, null));
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                } else {
                    if (iG == -1 && z) {
                        return;
                    }
                    if (iG == -1) {
                        throw new MediaInfoRetriever$InvalidMediaException("Invalid media specified=" + m58Var.c);
                    }
                }
            } else {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
        }
    }
}
