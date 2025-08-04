package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class a4b extends jh0 {
    public static final uae X = new uae("privacy.restricted", null, null);
    public final long c;
    public final List o;

    public a4b(long j, List list) {
        super(X);
        this.c = j;
        this.o = list;
    }

    @Override // defpackage.jh0, defpackage.kh0
    public final String toString() {
        return "PrivacyRestrictedError{chatId=" + this.c + ", contactIds=" + this.o + '}';
    }
}
