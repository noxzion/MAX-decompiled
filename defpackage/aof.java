package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class aof implements kkf {
    public static final aof X;
    public static final aof Y;
    public static final aof Z;
    public static final aof o;
    public static final aof w0;
    public static final aof x0;
    public static final /* synthetic */ aof[] y0;
    public static final /* synthetic */ pz4 z0;
    public final String a;
    public final String b;
    public final Integer c;

    static {
        aof aofVar = new aof("SECURE_SAVE_KEY", 0, "WebAppSecureStorageSaveKey", "secure_storage_save_key", 1);
        o = aofVar;
        aof aofVar2 = new aof("SECURE_GET_KEY", 1, "WebAppSecureStorageGetKey", "secure_storage_get_key", 2);
        X = aofVar2;
        aof aofVar3 = new aof("SECURE_CLEAR_KEYS", 2, "WebAppSecureStorageClear", "secure_storage_clear", 4);
        Y = aofVar3;
        aof aofVar4 = new aof("SAVE_KEY", 3, "WebAppDeviceStorageSaveKey", "device_storage_save_key", 5);
        Z = aofVar4;
        aof aofVar5 = new aof("GET_KEY", 4, "WebAppDeviceStorageGetKey", "device_storage_get_key", 6);
        w0 = aofVar5;
        aof aofVar6 = new aof("CLEAR_KEYS", 5, "WebAppDeviceStorageClear", "device_storage_clear", 7);
        x0 = aofVar6;
        aof[] aofVarArr = {aofVar, aofVar2, aofVar3, aofVar4, aofVar5, aofVar6};
        y0 = aofVarArr;
        z0 = new pz4(aofVarArr);
    }

    public aof(String str, int i, String str2, String str3, Integer num) {
        this.a = str2;
        this.b = str3;
        this.c = num;
    }

    public static aof valueOf(String str) {
        return (aof) Enum.valueOf(aof.class, str);
    }

    public static aof[] values() {
        return (aof[]) y0.clone();
    }

    @Override // defpackage.kkf
    public final Integer a() {
        return this.c;
    }

    @Override // defpackage.kkf
    public final String b() {
        return this.a;
    }

    @Override // defpackage.kkf
    public final String c() {
        return this.b;
    }
}
