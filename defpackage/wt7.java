package defpackage;

import java.util.List;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class wt7 implements xt7, yt7 {
    public static final /* synthetic */ k77[] h = {new hc9(wt7.class, "messageDb", "getMessageDb()Lru/ok/tamtam/messages/MessageDb;"), c3d.g(m7c.a, wt7.class, "messageModel", "getMessageModel()Lone/me/messages/list/loader/MessageModel;"), new hc9(wt7.class, "senderContact", "getSenderContact()Lru/ok/tamtam/contacts/Contact;"), new hc9(wt7.class, "messageModels", "getMessageModels()Ljava/util/List;")};
    public final i22 a;
    public final o1b b;
    public final int c;
    public final lv1 d = new lv1(24, false);
    public final lv1 e = new lv1(24, false);
    public final lv1 f = new lv1(24, false);
    public final lv1 g = new lv1(24, false);

    public wt7(i22 i22Var, o1b o1bVar, int i) {
        this.a = i22Var;
        this.b = o1bVar;
        this.c = i;
    }

    public final vo8 a() {
        return (vo8) this.d.T0(this, h[0]);
    }

    public final MessageModel b() {
        return (MessageModel) this.e.T0(this, h[1]);
    }

    public final List c() {
        return (List) this.g.T0(this, h[3]);
    }

    public final tf3 d() {
        return (tf3) this.f.T0(this, h[2]);
    }
}
