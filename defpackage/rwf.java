package defpackage;

import java.nio.ByteBuffer;
import org.webrtc.EncodedImage;

/* loaded from: classes2.dex */
public final class rwf extends Thread {
    public ByteBuffer X;
    public EncodedImage Y;
    public final /* synthetic */ hz5 Z;
    public final Object a = new Object();
    public final Object b = new Object();
    public az3 c;
    public volatile boolean o;

    public rwf(hz5 hz5Var, az3 az3Var) {
        this.Z = hz5Var;
        this.c = az3Var;
        setName("SSFrameSender");
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x011b, code lost:
    
        r18.o = true;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwf.run():void");
    }
}
