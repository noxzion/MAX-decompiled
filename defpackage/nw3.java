package defpackage;

import android.content.Context;
import android.media.MediaCodec;

/* loaded from: classes.dex */
public final class nw3 {
    public Object a;
    public Object b;
    public int c;
    public Object d;
    public Object e;
    public int f;
    public int g;
    public int h;
    public final Object i;
    public Object j;

    public nw3(ocd ocdVar, Context context, fe1 fe1Var, xwb xwbVar) {
        this.a = ocdVar;
        this.b = context;
        this.d = fe1Var;
        this.e = xwbVar;
        this.i = new zzc();
    }

    public nw3(int i) {
        otf otfVar;
        switch (i) {
            case 1:
                MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
                this.i = cryptoInfo;
                this.j = oze.a >= 24 ? new qe4(cryptoInfo) : null;
                break;
            default:
                MediaCodec.CryptoInfo cryptoInfo2 = new MediaCodec.CryptoInfo();
                this.i = cryptoInfo2;
                if (mze.a >= 24) {
                    otfVar = new otf();
                    otfVar.a = cryptoInfo2;
                    otfVar.b = new MediaCodec.CryptoInfo.Pattern(0, 0);
                } else {
                    otfVar = null;
                }
                this.j = otfVar;
                break;
        }
    }
}
