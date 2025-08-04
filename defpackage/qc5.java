package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class qc5 {
    public static final /* synthetic */ qc5[] a = {new qc5("ALREADY_DOWNLOADING", 0), new qc5("FILE_IS_NULL", 1), new qc5("INTERRUPTED", 2), new qc5("FAIL", 3), new qc5("CANCELLED", 4), new qc5("MAX_FAIL_COUNT", 5)};

    /* JADX INFO: Fake field, exist only in values array */
    qc5 EF5;

    public static qc5 valueOf(String str) {
        return (qc5) Enum.valueOf(qc5.class, str);
    }

    public static qc5[] values() {
        return (qc5[]) a.clone();
    }
}
