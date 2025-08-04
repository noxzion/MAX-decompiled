package ru.ok.tracer.disk.usage;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.da6;
import defpackage.di4;
import defpackage.ei4;
import defpackage.hhd;
import defpackage.hw4;
import defpackage.l8;
import defpackage.ng5;
import defpackage.o23;
import defpackage.q23;
import defpackage.r7e;
import defpackage.zo4;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lru/ok/tracer/disk/usage/DiskUsageWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "ei4", "tracer-disk-usage_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes2.dex */
public final class DiskUsageWorker extends Worker {
    public final r7e b;

    public DiskUsageWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.b = new r7e(l8.c);
    }

    public static String c(long j, LinkedHashMap linkedHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jSONObject2.put(((da6) entry.getKey()).a, d((ei4) entry.getValue()));
        }
        jSONObject.put("consumers", jSONObject2);
        jSONObject.put("total_size", j);
        return jSONObject.toString();
    }

    public static JSONObject d(ei4 ei4Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("size", ei4Var.a);
        jSONObject.put("name", ei4Var.b);
        if (ei4Var.c) {
            jSONObject.put("is_dir", true);
        }
        if (ei4Var.e) {
            jSONObject.put("is_overflow", true);
        }
        if (ei4Var.f) {
            jSONObject.put("is_excluded", true);
        }
        List list = ei4Var.d;
        if (!list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(jSONArray.put(d((ei4) it.next())));
            }
            jSONObject.put("children", jSONArray);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    public static ei4 g(File file, int i, ArrayList arrayList) {
        boolean z;
        ?? arrayList2;
        boolean z2;
        boolean z3;
        List listSubList;
        if (arrayList.contains(file)) {
            Objects.toString(file);
            return new ei4(0L, file.getName(), false, null, false, true, 28);
        }
        if (!file.isDirectory()) {
            return new ei4(file.length(), file.getName(), false, null, false, false, 60);
        }
        try {
            File parentFile = file.getParentFile();
            File file2 = parentFile == null ? file : new File(parentFile.getCanonicalFile(), file.getName());
            z = !hhd.f(file2.getCanonicalFile(), file2.getAbsoluteFile());
        } catch (IOException unused) {
            z = false;
        }
        if (z) {
            return new ei4(0L, file.getName(), true, null, false, false, 56);
        }
        File[] fileArrListFiles = file.listFiles();
        hw4 hw4Var = hw4.a;
        if (fileArrListFiles != null) {
            arrayList2 = new ArrayList(fileArrListFiles.length);
            for (File file3 : fileArrListFiles) {
                arrayList2.add(g(file3, i + 1, arrayList));
            }
        } else {
            arrayList2 = hw4Var;
        }
        long j = 4096;
        Iterator it = arrayList2.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((ei4) it.next()).a;
        }
        long j3 = j + j2;
        if (i > 6) {
            file.toString();
            z2 = true;
        } else {
            z2 = false;
            hw4Var = arrayList2;
        }
        List listM0 = o23.m0(hw4Var, new zo4(25));
        if (listM0.size() > 20) {
            file.toString();
            listSubList = listM0.subList(0, 20);
            z3 = true;
        } else {
            z3 = z2;
            listSubList = listM0;
        }
        return new ei4(j3, file.getName(), true, listSubList, z3, false, 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (defpackage.kxb.b.i(r5) == 0) goto L13;
     */
    @Override // androidx.work.Worker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.gh7 b() {
        /*
            r8 = this;
            x3a r1 = defpackage.hwf.a
            boolean r0 = defpackage.xhd.h(r1)
            if (r0 == 0) goto Ld
            fh7 r8 = defpackage.gh7.b()
            return r8
        Ld:
            zy3 r0 = r8.getInputData()
            java.lang.String r2 = "probability"
            r3 = 0
            long r5 = r0.d(r2, r3)
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L1f
            goto Ld0
        L1f:
            if (r0 != 0) goto L22
            goto L31
        L22:
            jxb r0 = defpackage.kxb.a
            r0.getClass()
            d3 r0 = defpackage.kxb.b
            long r5 = r0.i(r5)
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto Ld0
        L31:
            android.content.Context r0 = r8.getApplicationContext()
            android.content.pm.ApplicationInfo r2 = r0.getApplicationInfo()
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.lang.String r6 = r2.dataDir     // Catch: java.lang.Exception -> Lcb
            da6 r7 = defpackage.da6.INTERNAL_DATA     // Catch: java.lang.Exception -> Lcb
            r8.e(r6, r7, r5)     // Catch: java.lang.Exception -> Lcb
            r6 = 0
            java.io.File r0 = r0.getExternalFilesDir(r6)     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L57
            java.io.File r0 = r0.getParentFile()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Exception -> Lcb
            goto L58
        L57:
            r0 = r6
        L58:
            da6 r7 = defpackage.da6.EXTERNAL_DATA     // Catch: java.lang.Exception -> Lcb
            r8.e(r0, r7, r5)     // Catch: java.lang.Exception -> Lcb
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> Lcb
            java.lang.String r2 = r2.sourceDir     // Catch: java.lang.Exception -> Lcb
            r0.<init>(r2)     // Catch: java.lang.Exception -> Lcb
            java.io.File r0 = r0.getParentFile()     // Catch: java.lang.Exception -> Lcb
            if (r0 == 0) goto L6e
            java.lang.String r6 = r0.getPath()     // Catch: java.lang.Exception -> Lcb
        L6e:
            da6 r0 = defpackage.da6.SRC     // Catch: java.lang.Exception -> Lcb
            r8.e(r6, r0, r5)     // Catch: java.lang.Exception -> Lcb
            java.util.Collection r0 = r5.values()     // Catch: java.lang.Exception -> Lcb
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lcb
        L7b:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Exception -> Lcb
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Exception -> Lcb
            ei4 r2 = (defpackage.ei4) r2     // Catch: java.lang.Exception -> Lcb
            long r6 = r2.a     // Catch: java.lang.Exception -> Lcb
            long r3 = r3 + r6
            goto L7b
        L8b:
            r7e r0 = r8.b     // Catch: java.lang.Exception -> Lcb
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lcb
            di4 r0 = (defpackage.di4) r0     // Catch: java.lang.Exception -> Lcb
            r0.getClass()     // Catch: java.lang.Exception -> Lcb
            r6 = 10737418240(0x280000000, double:5.3049894774E-314)
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 <= 0) goto Lc6
            android.content.Context r0 = r8.getApplicationContext()     // Catch: java.lang.Exception -> Lcb
            java.io.File r2 = defpackage.gf6.j(r0, r1)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r0 = c(r3, r5)     // Catch: java.lang.Exception -> Lcb
            defpackage.ng5.O(r2, r0)     // Catch: java.lang.Exception -> Lcb
            android.content.Context r0 = r8.getApplicationContext()     // Catch: java.lang.Exception -> Lcb
            java.lang.Long r4 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r8 = "limit"
            java.lang.String r3 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> Lcb
            java.util.Map r5 = java.util.Collections.singletonMap(r8, r3)     // Catch: java.lang.Exception -> Lcb
            r6 = 88
            r3 = 0
            defpackage.xhd.l(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lcb
        Lc6:
            fh7 r8 = defpackage.gh7.b()
            return r8
        Lcb:
            dh7 r8 = defpackage.gh7.a()
            return r8
        Ld0:
            fh7 r8 = defpackage.gh7.b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tracer.disk.usage.DiskUsageWorker.b():gh7");
    }

    public final void e(String str, da6 da6Var, LinkedHashMap linkedHashMap) {
        if (str == null) {
            return;
        }
        File file = new File(str);
        ((di4) this.b.getValue()).getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(ng5.N(file, ((String) it.next()).substring(da6Var.a.length() + 1)));
        }
        linkedHashMap.put(da6Var, g(file, 0, arrayList2));
    }
}
