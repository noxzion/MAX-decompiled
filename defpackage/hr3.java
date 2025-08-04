package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class hr3 extends jh0 {
    public final long c;
    public final List o;

    public hr3(uae uaeVar, long j, List list) {
        super(uaeVar);
        this.c = j;
        this.o = list;
    }

    @Override // defpackage.jh0, defpackage.kh0
    public final String toString() {
        return "ControlMessageAddError{chatId=" + this.c + ", contactIds=" + this.o + '}';
    }
}
