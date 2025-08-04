package defpackage;

import java.util.List;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class vt7 {
    public i22 a;
    public int b;
    public vo8 c;
    public MessageModel d;
    public o1b e;
    public List f = hw4.a;

    public final wt7 a(u16 u16Var) {
        u16Var.invoke(this);
        i22 i22Var = this.a;
        if (i22Var == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        int i = this.b;
        o1b o1bVar = this.e;
        if (o1bVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        wt7 wt7Var = new wt7(i22Var, o1bVar, i);
        vo8 vo8Var = this.c;
        if (vo8Var != null) {
            k77 k77Var = wt7.h[0];
            wt7Var.d.b = vo8Var;
        }
        MessageModel messageModel = this.d;
        if (messageModel != null) {
            k77 k77Var2 = wt7.h[1];
            wt7Var.e.b = messageModel;
        }
        List list = this.f;
        k77 k77Var3 = wt7.h[3];
        wt7Var.g.b = list;
        return wt7Var;
    }
}
