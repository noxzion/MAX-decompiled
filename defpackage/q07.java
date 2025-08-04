package defpackage;

import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.http.client.methods.HttpDelete;

/* loaded from: classes.dex */
public final class q07 {
    public static final String[] o = {"UPDATE", HttpDelete.METHOD_NAME, "INSERT"};
    public final aec a;
    public final Map b;
    public final Map c;
    public final LinkedHashMap d;
    public final String[] e;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public volatile boolean g;
    public volatile yz5 h;
    public final e06 i;
    public final nu7 j;
    public final ijc k;
    public final Object l;
    public final Object m;
    public final vp6 n;

    public q07(aec aecVar, HashMap map, HashMap map2, String... strArr) {
        this.a = aecVar;
        this.b = map;
        this.c = map2;
        int length = strArr.length;
        e06 e06Var = new e06();
        e06Var.b = new long[length];
        e06Var.c = new boolean[length];
        e06Var.o = new int[length];
        this.i = e06Var;
        nu7 nu7Var = new nu7();
        nu7Var.a = aecVar;
        nu7Var.b = Collections.newSetFromMap(new IdentityHashMap());
        this.j = nu7Var;
        this.k = new ijc();
        this.l = new Object();
        this.m = new Object();
        this.d = new LinkedHashMap();
        int length2 = strArr.length;
        String[] strArr2 = new String[length2];
        for (int i = 0; i < length2; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.d.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) this.b.get(strArr[i]);
            String lowerCase2 = str2 != null ? str2.toLowerCase(locale) : null;
            if (lowerCase2 != null) {
                lowerCase = lowerCase2;
            }
            strArr2[i] = lowerCase;
        }
        this.e = strArr2;
        for (Map.Entry entry : this.b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase3 = str3.toLowerCase(locale2);
            if (this.d.containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                LinkedHashMap linkedHashMap = this.d;
                linkedHashMap.put(lowerCase4, ju7.Q(linkedHashMap, lowerCase3));
            }
        }
        this.n = new vp6(1, this);
    }

    public final void a(n07 n07Var) {
        o07 o07Var;
        boolean z;
        String[] strArrD = d(n07Var.a);
        ArrayList arrayList = new ArrayList(strArrD.length);
        for (String str : strArrD) {
            Integer num = (Integer) this.d.get(str.toLowerCase(Locale.US));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str));
            }
            arrayList.add(num);
        }
        int[] iArrR0 = o23.r0(arrayList);
        o07 o07Var2 = new o07(n07Var, iArrR0, strArrD);
        synchronized (this.k) {
            o07Var = (o07) this.k.b(n07Var, o07Var2);
        }
        if (o07Var == null) {
            e06 e06Var = this.i;
            int[] iArrCopyOf = Arrays.copyOf(iArrR0, iArrR0.length);
            synchronized (e06Var) {
                z = false;
                for (int i : iArrCopyOf) {
                    long[] jArr = (long[]) e06Var.b;
                    long j = jArr[i];
                    jArr[i] = 1 + j;
                    if (j == 0) {
                        z = true;
                        e06Var.a = true;
                    }
                }
            }
            if (z) {
                aec aecVar = this.a;
                if (aecVar.n()) {
                    f(aecVar.h().getWritableDatabase());
                }
            }
        }
    }

    public final boolean b() {
        if (!this.a.n()) {
            return false;
        }
        if (!this.g) {
            this.a.h().getWritableDatabase();
        }
        return this.g;
    }

    public final void c(n07 n07Var) {
        o07 o07Var;
        boolean z;
        synchronized (this.k) {
            o07Var = (o07) this.k.c(n07Var);
        }
        if (o07Var != null) {
            e06 e06Var = this.i;
            int[] iArr = o07Var.b;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            synchronized (e06Var) {
                z = false;
                for (int i : iArrCopyOf) {
                    long[] jArr = (long[]) e06Var.b;
                    long j = jArr[i];
                    jArr[i] = j - 1;
                    if (j == 1) {
                        z = true;
                        e06Var.a = true;
                    }
                }
            }
            if (z) {
                aec aecVar = this.a;
                if (aecVar.n()) {
                    f(aecVar.h().getWritableDatabase());
                }
            }
        }
    }

    public final String[] d(String[] strArr) {
        u3d u3dVar = new u3d();
        for (String str : strArr) {
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            Map map = this.c;
            if (map.containsKey(lowerCase)) {
                u3dVar.addAll((Collection) map.get(str.toLowerCase(locale)));
            } else {
                u3dVar.add(str);
            }
        }
        return (String[]) z3d.h(u3dVar).toArray(new String[0]);
    }

    public final void e(sz5 sz5Var, int i) {
        sz5Var.U("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.e[i];
        String[] strArr = o;
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            StringBuilder sb = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb.append("`room_table_modification_trigger_" + str + '_' + str2 + '`');
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            sb.append(i);
            sb.append(" AND invalidated = 0; END");
            sz5Var.U(sb.toString());
        }
    }

    public final void f(sz5 sz5Var) {
        if (sz5Var.m0()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.a.i.readLock();
            lock.lock();
            try {
                synchronized (this.l) {
                    int[] iArrI = this.i.i();
                    if (iArrI == null) {
                        return;
                    }
                    if (sz5Var.n0()) {
                        sz5Var.n();
                    } else {
                        sz5Var.m();
                    }
                    try {
                        int length = iArrI.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = iArrI[i];
                            int i4 = i2 + 1;
                            if (i3 == 1) {
                                e(sz5Var, i2);
                            } else if (i3 == 2) {
                                String str = this.e[i2];
                                String[] strArr = o;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    String str2 = strArr[i5];
                                    StringBuilder sb = new StringBuilder("DROP TRIGGER IF EXISTS ");
                                    sb.append("`room_table_modification_trigger_" + str + '_' + str2 + '`');
                                    sz5Var.U(sb.toString());
                                }
                            }
                            i++;
                            i2 = i4;
                        }
                        sz5Var.r0();
                        sz5Var.S();
                    } catch (Throwable th) {
                        sz5Var.S();
                        throw th;
                    }
                }
            } finally {
                lock.unlock();
            }
        } catch (SQLiteException | IllegalStateException unused) {
        }
    }
}
