package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public final class xm0 extends kr7 {
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xm0(int i, int i2) {
        super(i);
        this.g = i2;
    }

    @Override // defpackage.kr7
    public Object a(Object obj) {
        switch (this.g) {
            case 3:
                lnd lndVar = (lnd) obj;
                return oad.b(lndVar.a, lndVar.b);
            default:
                return super.a(obj);
        }
    }

    @Override // defpackage.kr7
    public void b(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.g) {
            case 1:
                ((Bitmap) obj2).recycle();
                break;
        }
    }

    @Override // defpackage.kr7
    public int h(Object obj) {
        switch (this.g) {
            case 0:
                int iD = mn0.d((Bitmap) obj);
                if (iD < 1) {
                    return 1;
                }
                return iD;
            default:
                return super.h(obj);
        }
    }
}
