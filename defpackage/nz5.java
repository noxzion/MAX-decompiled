package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class nz5 implements l35, m35 {
    public static final hs1 X = new hs1();
    public static final hs1 Y = new hs1();
    public final /* synthetic */ int a;
    public final UUID b;
    public final MediaDrm c;
    public int o;

    public nz5(UUID uuid, int i) {
        this.a = i;
        switch (i) {
            case 1:
                uuid.getClass();
                UUID uuid2 = yu0.b;
                oyb.c("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
                this.b = uuid;
                MediaDrm mediaDrm = new MediaDrm((oze.a >= 27 || !yu0.c.equals(uuid)) ? uuid : uuid2);
                this.c = mediaDrm;
                this.o = 1;
                if (yu0.d.equals(uuid) && "ASUS_Z00AD".equals(oze.d)) {
                    mediaDrm.setPropertyString("securityLevel", "L3");
                    break;
                }
                break;
            default:
                uuid.getClass();
                UUID uuid3 = vu0.b;
                swb.d("Use C.CLEARKEY_UUID instead", !uuid3.equals(uuid));
                this.b = uuid;
                MediaDrm mediaDrm2 = new MediaDrm((mze.a >= 27 || !vu0.c.equals(uuid)) ? uuid : uuid3);
                this.c = mediaDrm2;
                this.o = 1;
                if (vu0.d.equals(uuid) && "ASUS_Z00AD".equals(mze.d)) {
                    mediaDrm2.setPropertyString("securityLevel", "L3");
                    break;
                }
                break;
        }
    }

    @Override // defpackage.l35
    public final Map a(byte[] bArr) {
        switch (this.a) {
        }
        return this.c.queryKeyStatus(bArr);
    }

    @Override // defpackage.l35
    public j35 b() {
        MediaDrm.ProvisionRequest provisionRequest = this.c.getProvisionRequest();
        return new j35(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // defpackage.l35
    public lw3 c(byte[] bArr) {
        int i = mze.a;
        UUID uuid = this.b;
        boolean z = i < 21 && vu0.d.equals(uuid) && "L3".equals(this.c.getPropertyString("securityLevel"));
        if (i < 27 && vu0.c.equals(uuid)) {
            uuid = vu0.b;
        }
        return new iz5(uuid, bArr, z);
    }

    @Override // defpackage.l35
    public final byte[] d() {
        switch (this.a) {
        }
        return this.c.openSession();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // defpackage.l35
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(byte[] r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            r6 = this;
            int r0 = r6.a
            switch(r0) {
                case 0: goto L7a;
                default: goto L5;
            }
        L5:
            int r0 = defpackage.oze.a
            r1 = 31
            r2 = 0
            java.util.UUID r3 = r6.b
            r4 = 1
            if (r0 < r1) goto L50
            java.util.UUID r0 = defpackage.yu0.d
            boolean r0 = r3.equals(r0)
            android.media.MediaDrm r1 = r6.c
            if (r0 == 0) goto L43
            java.lang.String r0 = "version"
            java.lang.String r0 = r1.getPropertyString(r0)
            java.lang.String r5 = "v5."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L41
            java.lang.String r5 = "14."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L41
            java.lang.String r5 = "15."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L41
            java.lang.String r5 = "16.0"
            boolean r0 = r0.startsWith(r5)
            if (r0 != 0) goto L41
            r0 = r4
            goto L49
        L41:
            r0 = r2
            goto L49
        L43:
            java.util.UUID r0 = defpackage.yu0.c
            boolean r0 = r3.equals(r0)
        L49:
            if (r0 == 0) goto L50
            boolean r7 = defpackage.mz5.a(r1, r8)
            goto L70
        L50:
            r0 = 0
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch: java.lang.Throwable -> L63 android.media.MediaCryptoException -> L6a
            r1.<init>(r3, r7)     // Catch: java.lang.Throwable -> L63 android.media.MediaCryptoException -> L6a
            boolean r7 = r1.requiresSecureDecoderComponent(r8)     // Catch: java.lang.Throwable -> L5e android.media.MediaCryptoException -> L61
            r1.release()
            goto L70
        L5e:
            r6 = move-exception
            r0 = r1
            goto L64
        L61:
            r0 = r1
            goto L6a
        L63:
            r6 = move-exception
        L64:
            if (r0 == 0) goto L69
            r0.release()
        L69:
            throw r6
        L6a:
            if (r0 == 0) goto L6f
            r0.release()
        L6f:
            r7 = r4
        L70:
            if (r7 == 0) goto L79
            boolean r6 = r6.f()
            if (r6 != 0) goto L79
            r2 = r4
        L79:
            return r2
        L7a:
            int r0 = defpackage.mze.a
            r1 = 31
            if (r0 < r1) goto L87
            android.media.MediaDrm r6 = r6.c
            boolean r6 = defpackage.lz5.a(r6, r8)
            goto L9c
        L87:
            android.media.MediaCrypto r0 = new android.media.MediaCrypto     // Catch: android.media.MediaCryptoException -> L9b
            java.util.UUID r6 = r6.b     // Catch: android.media.MediaCryptoException -> L9b
            r0.<init>(r6, r7)     // Catch: android.media.MediaCryptoException -> L9b
            boolean r6 = r0.requiresSecureDecoderComponent(r8)     // Catch: java.lang.Throwable -> L96
            r0.release()
            goto L9c
        L96:
            r6 = move-exception
            r0.release()
            throw r6
        L9b:
            r6 = 1
        L9c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.e(byte[], java.lang.String):boolean");
    }

    public boolean f() {
        return oze.a < 21 && yu0.d.equals(this.b) && "L3".equals(this.c.getPropertyString("securityLevel"));
    }

    @Override // defpackage.l35
    public final void g(byte[] bArr, byte[] bArr2) {
        switch (this.a) {
            case 0:
                this.c.restoreKeys(bArr, bArr2);
                break;
            default:
                this.c.restoreKeys(bArr, bArr2);
                break;
        }
    }

    @Override // defpackage.l35
    public final void h(byte[] bArr) {
        switch (this.a) {
            case 0:
                this.c.closeSession(bArr);
                break;
            default:
                this.c.closeSession(bArr);
                break;
        }
    }

    @Override // defpackage.l35
    public final byte[] i(byte[] bArr, byte[] bArr2) {
        switch (this.a) {
            case 0:
                if (vu0.c.equals(this.b) && mze.a < 27) {
                    try {
                        JSONObject jSONObject = new JSONObject(mze.n(bArr2));
                        StringBuilder sb = new StringBuilder("{\"keys\":[");
                        JSONArray jSONArray = jSONObject.getJSONArray("keys");
                        for (int i = 0; i < jSONArray.length(); i++) {
                            if (i != 0) {
                                sb.append(",");
                            }
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            sb.append("{\"k\":\"");
                            sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                            sb.append("\",\"kid\":\"");
                            sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                            sb.append("\",\"kty\":\"");
                            sb.append(jSONObject2.getString("kty"));
                            sb.append("\"}");
                        }
                        sb.append("]}");
                        bArr2 = sb.toString().getBytes(f22.c);
                    } catch (JSONException e) {
                        String strN = mze.n(bArr2);
                        oyb.b(strN.length() != 0 ? "Failed to adjust response data: ".concat(strN) : new String("Failed to adjust response data: "), e);
                    }
                }
                return this.c.provideKeyResponse(bArr, bArr2);
            default:
                if (yu0.c.equals(this.b) && oze.a < 27) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(oze.q(bArr2));
                        StringBuilder sb2 = new StringBuilder("{\"keys\":[");
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("keys");
                        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                            if (i2 != 0) {
                                sb2.append(",");
                            }
                            JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
                            sb2.append("{\"k\":\"");
                            sb2.append(jSONObject4.getString("k").replace('-', '+').replace('_', '/'));
                            sb2.append("\",\"kid\":\"");
                            sb2.append(jSONObject4.getString("kid").replace('-', '+').replace('_', '/'));
                            sb2.append("\",\"kty\":\"");
                            sb2.append(jSONObject4.getString("kty"));
                            sb2.append("\"}");
                        }
                        sb2.append("]}");
                        bArr2 = sb2.toString().getBytes(f22.c);
                    } catch (JSONException e2) {
                        ez3.B("Failed to adjust response data: ".concat(oze.q(bArr2)), e2);
                    }
                }
                return this.c.provideKeyResponse(bArr, bArr2);
        }
    }

    @Override // defpackage.l35
    public final void j(byte[] bArr) throws DeniedByServerException {
        switch (this.a) {
            case 0:
                this.c.provideProvisionResponse(bArr);
                break;
            default:
                this.c.provideProvisionResponse(bArr);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0192  */
    @Override // defpackage.l35
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.h35 k(byte[] r16, java.util.List r17, int r18, java.util.HashMap r19) throws android.media.NotProvisionedException {
        /*
            Method dump skipped, instructions count: 548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.k(byte[], java.util.List, int, java.util.HashMap):h35");
    }

    @Override // defpackage.l35
    public final int l() {
        switch (this.a) {
        }
        return 2;
    }

    @Override // defpackage.l35
    public void n(lv1 lv1Var) {
        this.c.setOnEventListener(new kz5(this, 0, lv1Var));
    }

    @Override // defpackage.m35
    public void o(mv4 mv4Var) {
        this.c.setOnEventListener(new kz5(this, 1, mv4Var));
    }

    @Override // defpackage.l35
    public void p(byte[] bArr, bza bzaVar) {
        if (mze.a >= 31) {
            lz5.b(this.c, bArr, bzaVar);
        }
    }

    @Override // defpackage.l35
    public final synchronized void release() {
        int i = this.a;
        synchronized (this) {
            switch (i) {
                case 0:
                    int i2 = this.o - 1;
                    this.o = i2;
                    if (i2 == 0) {
                        this.c.release();
                    }
                    return;
                default:
                    int i3 = this.o - 1;
                    this.o = i3;
                    if (i3 == 0) {
                        this.c.release();
                    }
                    return;
            }
        }
    }

    @Override // defpackage.m35
    public void w(byte[] bArr, cza czaVar) {
        if (oze.a >= 31) {
            try {
                mz5.b(this.c, bArr, czaVar);
            } catch (UnsupportedOperationException unused) {
                ez3.j0("setLogSessionId failed.");
            }
        }
    }

    @Override // defpackage.m35
    /* renamed from: b, reason: collision with other method in class */
    public k35 mo28b() {
        MediaDrm.ProvisionRequest provisionRequest = this.c.getProvisionRequest();
        return new k35(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // defpackage.m35
    /* renamed from: c, reason: collision with other method in class */
    public mw3 mo29c(byte[] bArr) {
        f();
        int i = oze.a;
        UUID uuid = this.b;
        if (i < 27 && yu0.c.equals(uuid)) {
            uuid = yu0.b;
        }
        return new jz5(uuid, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0197  */
    @Override // defpackage.m35
    /* renamed from: k, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.i35 mo30k(byte[] r17, java.util.List r18, int r19, java.util.HashMap r20) throws android.media.NotProvisionedException {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.mo30k(byte[], java.util.List, int, java.util.HashMap):i35");
    }
}
