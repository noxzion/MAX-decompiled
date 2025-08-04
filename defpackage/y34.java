package defpackage;

import android.media.MediaCodecInfo;
import android.util.Size;

/* loaded from: classes.dex */
public final /* synthetic */ class y34 implements lh7, n74, tn1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y34(int i, int i2, Object obj) {
        this.c = obj;
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.n74
    public int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.c;
        int i = this.a;
        int i2 = this.b;
        Size sizeH = by4.h(mediaCodecInfo, str, i, i2);
        if (sizeH == null) {
            return Integer.MAX_VALUE;
        }
        return Math.abs((i * i2) - (sizeH.getHeight() * sizeH.getWidth()));
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hd) obj).J((gd) this.c, this.a, this.b);
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        bb4 bb4Var = (bb4) this.c;
        bb4Var.getClass();
        bb4Var.e(new dr1(bb4Var, 23, new b90(this.a, this.b, sn1Var)), new ya4(sn1Var, 0));
        return "DefaultSurfaceProcessor#snapshot";
    }
}
