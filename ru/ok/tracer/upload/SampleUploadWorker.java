package ru.ok.tracer.upload;

import android.content.Context;
import android.net.Uri;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.be5;
import defpackage.c9e;
import defpackage.cu3;
import defpackage.gh7;
import defpackage.h2g;
import defpackage.ht7;
import defpackage.i3d;
import defpackage.jg8;
import defpackage.jjd;
import defpackage.ju7;
import defpackage.kxb;
import defpackage.mk9;
import defpackage.mm6;
import defpackage.n1g;
import defpackage.ng5;
import defpackage.nne;
import defpackage.o23;
import defpackage.om6;
import defpackage.p0e;
import defpackage.qe4;
import defpackage.qr4;
import defpackage.tm6;
import defpackage.urd;
import defpackage.ws4;
import defpackage.xie;
import defpackage.xs7;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lru/ok/tracer/upload/SampleUploadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "tracer-sample-upload_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes2.dex */
public final class SampleUploadWorker extends Worker {
    public SampleUploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final gh7 b() {
        File file;
        File file2 = null;
        try {
            file = new File(getInputData().e("tracer_sample_file_path"));
        } catch (Exception unused) {
        }
        try {
        } catch (Exception unused2) {
            file2 = file;
            if (file2 != null && file2.exists()) {
                file2.delete();
            }
            return gh7.b();
        }
        if (!file.exists()) {
            file.getPath();
            return gh7.b();
        }
        long jD = getInputData().d("tracer_sample_file_size", -1L);
        Long lValueOf = jD > 0 ? Long.valueOf(jD) : null;
        String strE = getInputData().e("tracer_sample_file_name");
        if (n1g.s(getApplicationContext().getPackageManager(), getApplicationContext().getPackageName()).getLongVersionCode() != getInputData().d("tracer_version_code", 0L)) {
            file.delete();
            return gh7.b();
        }
        String strC = c(strE, lValueOf);
        if (strC != null) {
            d(file, strC);
        }
        return gh7.b();
    }

    public final String c(String str, Long l) throws JSONException {
        nne nneVar = nne.a;
        String strA = nne.a();
        if (strA == null) {
            return null;
        }
        ht7 ht7Var = new ht7();
        Object obj = getInputData().a.get("tracer_custom_properties_keys");
        String[] strArr = obj instanceof String[] ? (String[]) obj : null;
        if (strArr == null) {
            strArr = new String[0];
        }
        for (String str2 : strArr) {
            String strE = getInputData().e(str2);
            if (strE != null) {
                ht7Var.put(str2, strE);
            }
        }
        ht7 ht7VarB = ht7Var.b();
        nne nneVar2 = nne.a;
        i3d i3dVar = nne.e;
        if (i3dVar == null) {
            i3dVar = null;
        }
        c9e c9eVarC = i3dVar.c();
        if (!ht7VarB.isEmpty()) {
            Map map = c9eVarC.m;
            LinkedHashMap linkedHashMap = new LinkedHashMap(ht7VarB);
            linkedHashMap.putAll(map);
            c9eVarC = c9e.a(c9eVarC, false, linkedHashMap, 12287);
        }
        JSONObject jSONObjectS = xs7.S(c9eVarC);
        jSONObjectS.put("feature", getInputData().e("tracer_feature_name"));
        jSONObjectS.put("sampleSize", l);
        jSONObjectS.put("sampleFileName", str);
        if (getInputData().b("tracer_has_attr1", false)) {
            jSONObjectS.put("attr1", getInputData().d("tracer_attr1", 0L));
        }
        if (getInputData().b("tracer_has_attr2", false)) {
            jSONObjectS.put("attr2", getInputData().d("tracer_attr2", 0L));
        }
        if (getInputData().e("tracer_feature_tag") != null) {
            jSONObjectS.put("tag", getInputData().e("tracer_feature_tag"));
        }
        Object obj2 = nne.c().get(xie.a);
        if ((obj2 instanceof cu3 ? (cu3) obj2 : null) == null) {
            ju7.W(new LinkedHashMap());
        }
        jg8 jg8Var = new jg8(Uri.parse("https://sdk-api.apptracer.ru").buildUpon().appendEncodedPath("api/sample/initUpload").appendQueryParameter("sampleToken", strA).toString(), mk9.h("application/json; charset=utf-8", jSONObjectS.toString()));
        jSONObjectS.toString();
        om6 om6VarB = ((tm6) nne.h.getValue()).b(jg8Var);
        try {
            be5 be5Var = (be5) om6VarB.o;
            if (be5Var == null) {
                urd.l(om6VarB, null);
                return null;
            }
            JSONObject jSONObject = new JSONObject(p0e.L((byte[]) be5Var.c));
            qr4.t(jSONObject, getInputData().e("tracer_feature_name"), getInputData().e("tracer_feature_tag"));
            if (om6VarB.b != 200) {
                urd.l(om6VarB, null);
                return null;
            }
            String string = jSONObject.getString("uploadToken");
            urd.l(om6VarB, null);
            return string;
        } finally {
        }
    }

    public final void d(File file, String str) throws IOException {
        om6 om6VarB;
        byte[] bArr;
        String str2;
        if (getInputData().b("tracer_feature_uze_gzip", true)) {
            Context applicationContext = getApplicationContext();
            String string = getId().toString();
            String strB = xs7.B();
            if (strB.equals(applicationContext.getPackageName())) {
                str2 = "tracer";
            } else {
                str2 = "tracer-" + Uri.encode(strB.replace(':', '-'));
            }
            File file2 = new File(applicationContext.getCacheDir(), str2);
            h2g.t(file2);
            File fileN = ng5.N(file2, string.concat(".tmp"));
            try {
                jjd.p(file, fileN);
                file.length();
                fileN.length();
                file.delete();
                file = fileN;
            } catch (IOException e) {
                fileN.delete();
                throw e;
            }
        } else {
            file.length();
        }
        nne nneVar = nne.a;
        Object obj = nne.c().get(xie.a);
        if ((obj instanceof cu3 ? (cu3) obj : null) == null) {
            ju7.W(new LinkedHashMap());
        }
        String string2 = Uri.parse("https://sdk-api.apptracer.ru").buildUpon().appendEncodedPath("api/sample/upload").appendQueryParameter("uploadToken", str).toString();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mm6("file", "sample", "application/octet-stream", new qe4(file)));
        kxb.a.getClass();
        try {
            om6VarB = ((tm6) nne.h.getValue()).b(new jg8(string2, new ws4(String.format("------------%016x", Arrays.copyOf(new Object[]{Long.valueOf(kxb.b.h())}, 1)), o23.s0(arrayList))));
        } catch (Exception unused) {
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
        try {
            be5 be5Var = (be5) om6VarB.o;
            qr4.s((be5Var == null || (bArr = (byte[]) be5Var.c) == null) ? null : p0e.L(bArr), getInputData().e("tracer_feature_name"), getInputData().e("tracer_feature_tag"));
            urd.l(om6VarB, null);
            file.delete();
        } finally {
        }
    }
}
