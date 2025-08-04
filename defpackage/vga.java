package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vga {
    public static final vga a;
    public static final vga b;
    public static final /* synthetic */ vga[] c;

    static {
        vga vgaVar = new vga("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        a = vgaVar;
        vga vgaVar2 = new vga("DROP_WORK_REQUEST", 1);
        b = vgaVar2;
        c = new vga[]{vgaVar, vgaVar2};
    }

    public static vga valueOf(String str) {
        return (vga) Enum.valueOf(vga.class, str);
    }

    public static vga[] values() {
        return (vga[]) c.clone();
    }
}
