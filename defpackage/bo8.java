package defpackage;

/* loaded from: classes2.dex */
public final class bo8 {
    public final t97 a;
    public final t97 b;

    public bo8(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public final void a(long j, int i, js8 js8Var, int i2) {
        String str;
        bd bdVar = (bd) this.a.getValue();
        wia wiaVar = new wia("message_id", Long.valueOf(j));
        int i3 = 1;
        if (i != 1) {
            i3 = 2;
            if (i != 2) {
                i3 = 3;
                if (i != 3) {
                    throw null;
                }
            }
        }
        yr yrVarH = jjd.h(wiaVar, new wia("element_type", Integer.valueOf(i3)), new wia("source_id", Long.valueOf(js8Var.a)), new wia("source_type", Integer.valueOf(js8Var.b)));
        a07 a07Var = new a07();
        a07Var.a = System.currentTimeMillis();
        a07Var.c = "MESSAGE_CLICKABLE_ELEMENT_ACTIONS";
        if (i2 == 1) {
            str = "clicked_clickable_element";
        } else if (i2 == 2) {
            str = "clicked_copy";
        } else if (i2 == 3) {
            str = "clicked_open_link";
        } else if (i2 == 4) {
            str = "clicked_open_mail";
        } else {
            if (i2 != 5) {
                throw null;
            }
            str = "clicked_call";
        }
        a07Var.o = str;
        t97 t97Var = this.b;
        a07Var.b = ((lqc) ((f03) t97Var.getValue())).s();
        a07Var.c(yrVarH);
        a07Var.X = ((i03) ((f03) t97Var.getValue())).D();
        bdVar.j(a07Var.d());
    }
}
