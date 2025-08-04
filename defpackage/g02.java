package defpackage;

import android.media.MediaDrmException;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.ok.tamtam.upload.messages.MessageUploadException;

/* loaded from: classes2.dex */
public final class g02 implements of3, i13, y1e, n96, l35 {
    public static g02 w0;
    public final /* synthetic */ int a;
    public static final long[] b = new long[0];
    public static final g02 c = new g02(2);
    public static final g02 o = new g02(3);
    public static final g02 X = new g02(4);
    public static final g02 Y = new g02(5);
    public static final /* synthetic */ g02 Z = new g02(6);

    public /* synthetic */ g02(int i) {
        this.a = i;
    }

    @Override // defpackage.l35
    public Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        z2f z2fVar = (z2f) obj;
        if (!z2fVar.b || !lp.o(z2fVar.d)) {
            throw new MessageUploadException("conversion failed");
        }
    }

    @Override // defpackage.l35
    public j35 b() {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public lw3 c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public byte[] d() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.l35
    public boolean e(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public void g(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public void h(byte[] bArr) {
    }

    @Override // defpackage.l35
    public byte[] i(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public void j(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public h35 k(byte[] bArr, List list, int i, HashMap map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.l35
    public int l() {
        return 1;
    }

    @Override // defpackage.l35
    public void n(lv1 lv1Var) {
    }

    @Override // defpackage.y1e
    public n6g o(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i = zgc.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? gwf.o(bundle) : gwf.o(null);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    @Override // defpackage.i13
    public defpackage.lbe q(defpackage.ws8 r35) {
        /*
            Method dump skipped, instructions count: 2144
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g02.q(ws8):lbe");
    }

    @Override // defpackage.l35
    public void release() {
    }
}
