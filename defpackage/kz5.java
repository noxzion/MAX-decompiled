package defpackage;

import android.media.MediaDrm;

/* loaded from: classes.dex */
public final /* synthetic */ class kz5 implements MediaDrm.OnEventListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kz5(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.media.MediaDrm.OnEventListener
    public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        switch (this.a) {
            case 0:
                nz5 nz5Var = (nz5) this.b;
                lv1 lv1Var = (lv1) this.c;
                nz5Var.getClass();
                fx fxVar = ((y64) lv1Var.b).y;
                fxVar.getClass();
                fxVar.obtainMessage(i, bArr).sendToTarget();
                break;
            default:
                nz5 nz5Var2 = (nz5) this.b;
                mv4 mv4Var = (mv4) this.c;
                nz5Var2.getClass();
                fx fxVar2 = ((z64) mv4Var.b).y;
                fxVar2.getClass();
                fxVar2.obtainMessage(i, bArr).sendToTarget();
                break;
        }
    }
}
