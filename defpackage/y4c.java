package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y4c {
    public static final y4c a;
    public static final y4c b;
    public static final /* synthetic */ y4c[] c;

    /* JADX INFO: Fake field, exist only in values array */
    y4c EF0;

    static {
        y4c y4cVar = new y4c("UNDEFINE", 0);
        y4c y4cVar2 = new y4c("OWNER_EXIT", 1);
        a = y4cVar2;
        y4c y4cVar3 = new y4c("RECORD_STOP", 2);
        b = y4cVar3;
        c = new y4c[]{y4cVar, y4cVar2, y4cVar3};
    }

    public static y4c valueOf(String str) {
        return (y4c) Enum.valueOf(y4c.class, str);
    }

    public static y4c[] values() {
        return (y4c[]) c.clone();
    }
}
