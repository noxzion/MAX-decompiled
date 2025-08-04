package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ d32(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        i26 i26Var;
        switch (this.a) {
            case 0:
                ((i26) this.b).invoke((jh8) this.c, ((e32) this.o).a);
                break;
            case 1:
                ((i26) this.b).invoke((oh8) this.c, ((e32) this.o).a);
                break;
            case 2:
                ((i26) this.b).invoke((qh8) this.c, ((e32) this.o).a);
                break;
            case 3:
                ((i26) this.b).invoke((rn2) this.c, (p32) this.o);
                break;
            case 4:
                ((i26) this.b).invoke(Long.valueOf(((pi2) this.c).a), ((pp2) this.o).a);
                break;
            case 5:
                ((i26) this.b).invoke((fn3) this.c, (kh3) this.o);
                break;
            case 6:
                ((i26) this.b).invoke(Long.valueOf(((y75) this.c).a), ((w75) this.o).a);
                break;
            case 7:
                ((i26) this.b).invoke(Long.valueOf(((y75) this.c).a), ((a85) this.o).a);
                break;
            case 8:
                a30 a30Var = (a30) this.b;
                u16 u16Var = (u16) a30Var.Y;
                if (u16Var != null) {
                    boolean zBooleanValue = ((Boolean) u16Var.invoke(((gda) this.c).getTabItem())).booleanValue();
                    if (zBooleanValue && (i26Var = (i26) a30Var.Z) != null) {
                        i26Var.invoke(view, (sz9) this.o);
                        break;
                    }
                }
                break;
            default:
                ((i26) this.b).invoke((w96) this.c, (p32) this.o);
                break;
        }
        return true;
    }
}
