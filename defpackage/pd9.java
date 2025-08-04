package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class pd9 implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pd9(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.j6
    public final void run() {
        Object obj = this.c;
        int i = 1;
        Object obj2 = this.d;
        Object obj3 = this.b;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vd9 vd9Var = (vd9) obj3;
                vd9Var.getClass();
                mif mifVar = (mif) obj;
                mifVar.Y = (Uri) obj2;
                vd9Var.y0 = mifVar.d();
                vd9Var.d2();
                vd9Var.f2(new od9(vd9Var, i));
                return;
            default:
                long jM = ((lqc) ((n2c) obj3).b).m();
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                for (int i3 = 0; i3 < list.size(); i3++) {
                    arrayList.add(j2c.a((f2c) list.get(i3), jM - i3));
                }
                b2c b2cVar = (b2c) obj;
                aec aecVar = b2cVar.a;
                aecVar.c();
                try {
                    new w63(new y63(2, new g74(11, b2cVar)), i2, new y63(2, new a2c(b2cVar, arrayList, i2))).a();
                    aecVar.r();
                    return;
                } finally {
                    aecVar.l();
                }
        }
    }
}
