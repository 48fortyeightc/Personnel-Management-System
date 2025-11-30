<template>
  <div class="page">
    <header class="hero">
      <div>
        <p class="eyebrow">Personnel Suite</p>
        <h1>人事管理驾驶舱</h1>
        <p class="subtext">覆盖首页、权限、财务、系统、考勤的全流程管理</p>
      </div>
      <div class="pill">B/S · SpringBoot · Vue · MyBatis-Plus</div>
    </header>

    <div v-if="feedback.message" class="feedback" :data-type="feedback.type">
      {{ feedback.message }}
    </div>

    <div v-if="!isLoggedIn" class="login-card">
      <h2>登录</h2>
      <p class="muted">请输入用户名与密码访问系统</p>
      <div class="form-column">
        <label class="field">
          <span>用户名</span>
          <input v-model="loginForm.username" placeholder="admin" />
        </label>
        <label class="field">
          <span>密码</span>
          <input v-model="loginForm.password" type="password" placeholder="请输入密码" />
        </label>
        <button class="primary" @click="login">登录并加载数据</button>
      </div>
      <p class="muted tiny">当前前后端本地运行，请先启动后端 http://localhost:8080</p>
    </div>

    <template v-else>
      <nav class="tabs">
        <button
          v-for="item in sections"
          :key="item.key"
          :class="['tab', activeSection === item.key ? 'active' : '']"
          @click="activeSection = item.key"
        >
          {{ item.label }}
        </button>
        <button class="ghost" @click="loadEverything">刷新数据</button>
        <button class="ghost" @click="logout">退出登录</button>
      </nav>

      <div v-if="loading" class="loading">正在拉取数据...</div>

      <section v-if="activeSection === 'home'" class="grid">
        <div class="card">
          <div class="card-head">
            <h3>个人信息</h3>
            <span class="badge display">展示型</span>
          </div>
          <div v-if="home?.personalInfo">
            <p><strong>{{ home.personalInfo.fullName || '—' }}</strong> / {{ home.personalInfo.username }}</p>
            <p>{{ home.personalInfo.email }}</p>
            <p>{{ home.personalInfo.phone }}</p>
            <p>部门：{{ home.personalInfo.departmentName || '未分配' }}</p>
            <p>角色：{{ home.personalInfo.roles?.join('、') || '未绑定' }}</p>
          </div>
        </div>
        <div class="card stats">
          <div>
            <p class="label">员工数</p>
            <p class="value">{{ home?.employeeCount ?? '-' }}</p>
          </div>
          <div>
            <p class="label">部门</p>
            <p class="value">{{ home?.departmentCount ?? '-' }}</p>
          </div>
          <div>
            <p class="label">待审批请假</p>
            <p class="value">{{ home?.pendingLeaves ?? '-' }}</p>
          </div>
          <div>
            <p class="label">薪资记录</p>
            <p class="value">{{ home?.runningPayrolls ?? '-' }}</p>
          </div>
          <div>
            <p class="label">城市</p>
            <p class="value">{{ home?.cityCount ?? '-' }}</p>
          </div>
          <div>
            <p class="label">角色</p>
            <p class="value">{{ home?.roleCount ?? '-' }}</p>
          </div>
          <div>
            <p class="label">菜单</p>
            <p class="value">{{ home?.menuCount ?? '-' }}</p>
          </div>
        </div>
      </section>

      <section v-if="activeSection === 'permission'" class="grid">
        <div class="card">
          <div class="card-head">
            <h3>角色管理</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>名称</span>
              <input v-model="roleForm.name" placeholder="角色名称" />
            </label>
            <label class="field">
              <span>编码</span>
              <input v-model="roleForm.code" placeholder="ADMIN / HR" />
            </label>
            <label class="field">
              <span>描述</span>
              <input v-model="roleForm.description" placeholder="描述" />
            </label>
            <button class="primary" @click="saveRole">保存角色</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>名称</th>
                <th>编码</th>
                <th>描述</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="role in roles" :key="role.id">
                <td>{{ role.name }}</td>
                <td>{{ role.code }}</td>
                <td>{{ role.description }}</td>
                <td><button class="ghost" @click="removeRole(role.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
          <div class="inline-actions">
            <a :href="`${apiBase}/roles/export`" class="ghost">导出 CSV</a>
          </div>
        </div>
      </section>

      <section v-if="activeSection === 'finance'" class="grid">
        <div class="card">
          <div class="card-head">
            <h3>薪资管理</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>员工</span>
              <select v-model="salaryForm.employeeId">
                <option value="">请选择员工</option>
                <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>月份</span>
              <select v-model="salaryForm.month">
                <option value="">请选择月份</option>
                <option v-for="m in months" :key="m" :value="m">{{ m }}</option>
              </select>
            </label>
            <label class="field">
              <span>应发</span>
              <input v-model.number="salaryForm.baseSalary" type="number" placeholder="基础薪资" />
            </label>
            <label class="field">
              <span>奖金</span>
              <input v-model.number="salaryForm.bonus" type="number" placeholder="奖金" />
            </label>
            <label class="field">
              <span>扣减</span>
              <input v-model.number="salaryForm.deductions" type="number" placeholder="扣减" />
            </label>
            <button class="primary" @click="saveSalary">保存薪资</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>员工</th>
                <th>月份</th>
                <th>应发</th>
                <th>奖金</th>
                <th>扣减</th>
                <th>实发</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in salaries" :key="item.id">
                <td>{{ employees.find((e) => e.id === item.employeeId)?.name || '-' }}</td>
                <td>{{ item.month }}</td>
                <td>{{ item.baseSalary }}</td>
                <td>{{ item.bonus }}</td>
                <td>{{ item.deductions }}</td>
                <td>{{ item.netPay }}</td>
                <td><button class="ghost" @click="removeSalary(item.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="card">
          <div class="card-head">
            <h3>五险一金</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>员工</span>
              <select v-model="benefitForm.employeeId">
                <option value="">请选择员工</option>
                <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>参保城市</span>
              <select v-model="benefitForm.cityId">
                <option value="">请选择城市</option>
                <option v-for="city in cities" :key="city.id" :value="city.id">{{ city.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>养老</span>
              <input v-model.number="benefitForm.pension" type="number" placeholder="养老" />
            </label>
            <label class="field">
              <span>医疗</span>
              <input v-model.number="benefitForm.medical" type="number" placeholder="医疗" />
            </label>
            <label class="field">
              <span>公积金</span>
              <input v-model.number="benefitForm.housingFund" type="number" placeholder="公积金" />
            </label>
            <button class="primary" @click="saveBenefit">保存</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>员工</th>
                <th>城市</th>
                <th>养老</th>
                <th>医疗</th>
                <th>失业</th>
                <th>工伤</th>
                <th>生育</th>
                <th>公积金</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="b in benefits" :key="b.id">
                <td>{{ employees.find((e) => e.id === b.employeeId)?.name || '-' }}</td>
                <td>{{ cities.find((c) => c.id === b.cityId)?.name || '-' }}</td>
                <td>{{ b.pension }}</td>
                <td>{{ b.medical }}</td>
                <td>{{ b.unemployment }}</td>
                <td>{{ b.injury }}</td>
                <td>{{ b.maternity }}</td>
                <td>{{ b.housingFund }}</td>
                <td><button class="ghost" @click="removeBenefit(b.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="card">
          <div class="card-head">
            <h3>参保城市</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>城市</span>
              <input v-model="cityForm.name" placeholder="城市" />
            </label>
            <label class="field">
              <span>省份</span>
              <input v-model="cityForm.province" placeholder="省份" />
            </label>
            <button class="primary" @click="saveCity">新增城市</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <div class="chips">
            <span v-for="c in cities" :key="c.id" class="chip">
              {{ c.province }} · {{ c.name }}
              <button class="chip-close" @click="removeCity(c.id)">×</button>
            </span>
          </div>
        </div>
      </section>

      <section v-if="activeSection === 'system'" class="grid">
        <div class="card">
          <div class="card-head">
            <h3>部门管理</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>部门名</span>
              <input v-model="deptForm.name" placeholder="部门名" />
            </label>
            <label class="field">
              <span>负责人</span>
              <input v-model="deptForm.manager" placeholder="负责人" />
            </label>
            <label class="field">
              <span>简介</span>
              <input v-model="deptForm.description" placeholder="简介" />
            </label>
            <button class="primary" @click="saveDepartment">保存部门</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>名称</th>
                <th>负责人</th>
                <th>描述</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="d in departments" :key="d.id">
                <td>{{ d.name }}</td>
                <td>{{ d.manager }}</td>
                <td>{{ d.description }}</td>
                <td><button class="ghost" @click="removeDepartment(d.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="card">
          <div class="card-head">
            <h3>员工管理</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>姓名</span>
              <input v-model="employeeForm.name" placeholder="姓名" />
            </label>
            <label class="field">
              <span>岗位</span>
              <input v-model="employeeForm.position" placeholder="岗位" />
            </label>
            <label class="field">
              <span>部门</span>
              <select v-model="employeeForm.departmentId">
                <option value="">请选择部门</option>
                <option v-for="d in departments" :key="d.id" :value="d.id">{{ d.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>入职日期</span>
              <input v-model="employeeForm.hireDate" type="date" />
            </label>
            <label class="field">
              <span>状态</span>
              <input v-model="employeeForm.status" placeholder="在职/离职" />
            </label>
            <button class="primary" @click="saveEmployee">保存员工</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>姓名</th>
                <th>岗位</th>
                <th>部门</th>
                <th>入职</th>
                <th>状态</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="emp in employees" :key="emp.id">
                <td>{{ emp.name }}</td>
                <td>{{ emp.position }}</td>
                <td>{{ departments.find((d) => d.id === emp.departmentId)?.name || '-' }}</td>
                <td>{{ emp.hireDate }}</td>
                <td>{{ emp.status }}</td>
                <td><button class="ghost" @click="removeEmployee(emp.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="card">
          <div class="card-head">
            <h3>文件管理</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>选择文件</span>
              <input type="file" ref="fileInput" />
            </label>
            <button class="primary" @click="uploadFile">上传文件</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>名称</th>
                <th>大小</th>
                <th>上传者</th>
                <th>时间</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="f in files" :key="f.id">
                <td><a :href="`http://localhost:8080${f.url}`" target="_blank">{{ f.fileName }}</a></td>
                <td>{{ (f.size / 1024).toFixed(1) }} KB</td>
                <td>{{ f.uploader }}</td>
                <td>{{ f.createdAt?.replace('T', ' ').substring(0, 16) }}</td>
                <td><button class="ghost" @click="removeFile(f.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>

      <section v-if="activeSection === 'attendance'" class="grid">
        <div class="card">
          <div class="card-head">
            <h3>考勤表现</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>员工</span>
              <select v-model="attendanceForm.employeeId">
                <option value="">请选择员工</option>
                <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>月份</span>
              <select v-model="attendanceForm.month">
                <option value="">请选择月份</option>
                <option v-for="m in months" :key="m" :value="m">{{ m }}</option>
              </select>
            </label>
            <label class="field">
              <span>出勤</span>
              <input v-model.number="attendanceForm.presentDays" type="number" placeholder="出勤天数" />
            </label>
            <label class="field">
              <span>缺勤</span>
              <input v-model.number="attendanceForm.absentDays" type="number" placeholder="缺勤天数" />
            </label>
            <label class="field">
              <span>加班</span>
              <input v-model.number="attendanceForm.overtimeHours" type="number" placeholder="加班小时" />
            </label>
            <label class="field">
              <span>评级</span>
              <input v-model="attendanceForm.performanceGrade" placeholder="评级" />
            </label>
            <button class="primary" @click="saveAttendance">保存表现</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>员工</th>
                <th>月份</th>
                <th>出勤</th>
                <th>缺勤</th>
                <th>加班</th>
                <th>评级</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="a in attendance" :key="a.id">
                <td>{{ employees.find((e) => e.id === a.employeeId)?.name || '-' }}</td>
                <td>{{ a.month }}</td>
                <td>{{ a.presentDays }}</td>
                <td>{{ a.absentDays }}</td>
                <td>{{ a.overtimeHours }}</td>
                <td>{{ a.performanceGrade }}</td>
                <td><button class="ghost" @click="removeAttendance(a.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>

        <div class="card">
          <div class="card-head">
            <h3>请假审批</h3>
            <span class="badge entry">录入型</span>
          </div>
          <div class="form-row">
            <label class="field">
              <span>员工</span>
              <select v-model="leaveForm.employeeId">
                <option value="">请选择员工</option>
                <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }}</option>
              </select>
            </label>
            <label class="field">
              <span>开始日期</span>
              <input v-model="leaveForm.startDate" type="date" />
            </label>
            <label class="field">
              <span>结束日期</span>
              <input v-model="leaveForm.endDate" type="date" />
            </label>
            <label class="field">
              <span>类型</span>
              <input v-model="leaveForm.type" placeholder="年假/病假" />
            </label>
            <label class="field">
              <span>原因</span>
              <input v-model="leaveForm.reason" placeholder="请假原因" />
            </label>
            <button class="primary" @click="createLeave">提交申请</button>
          </div>
          <div class="card-head">
            <span class="badge display">展示型</span>
          </div>
          <table>
            <thead>
              <tr>
                <th>员工</th>
                <th>时间</th>
                <th>类型</th>
                <th>原因</th>
                <th>状态</th>
                <th></th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="l in leaves" :key="l.id">
                <td>{{ employees.find((e) => e.id === l.employeeId)?.name || '-' }}</td>
                <td>{{ l.startDate }} → {{ l.endDate }}</td>
                <td>{{ l.type }}</td>
                <td>{{ l.reason }}</td>
                <td>{{ l.status }}</td>
                <td class="actions">
                  <button class="ghost" @click="approveLeave(l.id, 'APPROVED')">通过</button>
                  <button class="ghost" @click="approveLeave(l.id, 'REJECTED')">驳回</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </section>
    </template>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue';

const apiBase = 'http://localhost:8080/api';
const sections = [
  { key: 'home', label: '首页' },
  { key: 'permission', label: '权限管理' },
  { key: 'finance', label: '财务管理' },
  { key: 'system', label: '系统管理' },
  { key: 'attendance', label: '考勤管理' }
];

const months = ['2025-11', '2025-12', '2026-01', '2026-02'];
const activeSection = ref('home');
const loading = ref(false);
const feedback = reactive({ message: '', type: 'success' });
const isLoggedIn = ref(false);
const loginForm = reactive({ username: 'admin', password: '' });

const home = ref(null);
const roles = ref([]);
const menus = ref([]);
const departments = ref([]);
const employees = ref([]);
const salaries = ref([]);
const benefits = ref([]);
const cities = ref([]);
const attendance = ref([]);
const leaves = ref([]);
const files = ref([]);

const roleForm = reactive({ name: '', code: '', description: '' });
const deptForm = reactive({ name: '', manager: '', description: '' });
const employeeForm = reactive({
  name: '',
  position: '',
  departmentId: '',
  hireDate: '',
  status: '在职',
  email: '',
  phone: '',
  cityId: ''
});
const cityForm = reactive({ name: '', province: '' });
const salaryForm = reactive({ employeeId: '', month: '', baseSalary: 0, bonus: 0, deductions: 0 });
const benefitForm = reactive({
  employeeId: '',
  cityId: '',
  pension: 0,
  medical: 0,
  unemployment: 0,
  injury: 0,
  maternity: 0,
  housingFund: 0
});
const attendanceForm = reactive({
  employeeId: '',
  month: '',
  presentDays: 20,
  absentDays: 0,
  overtimeHours: 0,
  performanceGrade: 'A'
});
const leaveForm = reactive({
  employeeId: '',
  startDate: '',
  endDate: '',
  type: '年假',
  reason: ''
});
const fileInput = ref(null);

const setFeedback = (message, type = 'success', duration = 2600) => {
  feedback.message = message;
  feedback.type = type;
  if (duration) {
    setTimeout(() => {
      if (feedback.message === message) feedback.message = '';
    }, duration);
  }
};

const handleError = (err, fallback = '操作失败，请稍后再试') => {
  console.error(err);
  const msg = err?.message || fallback;
  setFeedback(msg, 'error', 4000);
};

const getJson = async (path) => {
  const res = await fetch(`${apiBase}${path}`);
  if (!res.ok) throw new Error(await res.text());
  return res.json();
};

const sendJson = async (path, method, payload) => {
  const res = await fetch(`${apiBase}${path}`, {
    method,
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });
  if (!res.ok) throw new Error(await res.text());
  return res.json().catch(() => ({}));
};

const loadHome = async () => (home.value = await getJson('/home'));
const loadRoles = async () => (roles.value = await getJson('/roles'));
const loadMenus = async () => (menus.value = await getJson('/menus'));
const loadDepartments = async () => (departments.value = await getJson('/departments'));
const loadEmployees = async () => (employees.value = await getJson('/employees'));
const loadCities = async () => (cities.value = await getJson('/cities'));
const loadSalaries = async () => (salaries.value = await getJson('/salaries'));
const loadBenefits = async () => (benefits.value = await getJson('/benefits'));
const loadAttendance = async () => (attendance.value = await getJson('/attendance'));
const loadLeaves = async () => (leaves.value = await getJson('/leaves'));
const loadFiles = async () => (files.value = await getJson('/files'));

const loadEverything = async () => {
  if (!isLoggedIn.value) return;
  loading.value = true;
  try {
    await Promise.all([
      loadHome(),
      loadRoles(),
      loadMenus(),
      loadDepartments(),
      loadEmployees(),
      loadCities(),
      loadSalaries(),
      loadBenefits(),
      loadAttendance(),
      loadLeaves(),
      loadFiles()
    ]);
    setFeedback('数据已刷新', 'success');
  } catch (err) {
    handleError(err, '数据加载失败，请检查后端是否已启动');
  } finally {
    loading.value = false;
  }
};

const login = async () => {
  if (!loginForm.username || !loginForm.password) {
    setFeedback('请输入用户名与密码', 'error');
    return;
  }
  isLoggedIn.value = true;
  await loadEverything();
  setFeedback('登录成功，欢迎回来', 'success');
};

const logout = () => {
  isLoggedIn.value = false;
  feedback.message = '';
  home.value = null;
  roles.value = [];
  menus.value = [];
  departments.value = [];
  employees.value = [];
  salaries.value = [];
  benefits.value = [];
  cities.value = [];
  attendance.value = [];
  leaves.value = [];
  files.value = [];
};

const saveRole = async () => {
  try {
    await sendJson('/roles', 'POST', roleForm);
    Object.assign(roleForm, { name: '', code: '', description: '' });
    await loadRoles();
    setFeedback('角色已保存', 'success');
  } catch (err) {
    handleError(err, '保存角色失败');
  }
};

const saveDepartment = async () => {
  try {
    await sendJson('/departments', 'POST', deptForm);
    Object.assign(deptForm, { name: '', manager: '', description: '' });
    await loadDepartments();
    setFeedback('部门已保存', 'success');
  } catch (err) {
    handleError(err, '保存部门失败');
  }
};

const saveEmployee = async () => {
  try {
    const payload = { ...employeeForm, departmentId: employeeForm.departmentId || null, cityId: employeeForm.cityId || null };
    await sendJson('/employees', 'POST', payload);
    Object.assign(employeeForm, {
      name: '',
      position: '',
      departmentId: '',
      hireDate: '',
      status: '在职',
      email: '',
      phone: '',
      cityId: ''
    });
    await Promise.all([loadEmployees(), loadSalaries(), loadBenefits(), loadAttendance()]);
    setFeedback('员工已保存', 'success');
  } catch (err) {
    handleError(err, '保存员工失败');
  }
};

const saveCity = async () => {
  try {
    await sendJson('/cities', 'POST', cityForm);
    Object.assign(cityForm, { name: '', province: '' });
    await loadCities();
    setFeedback('参保城市已保存', 'success');
  } catch (err) {
    handleError(err, '保存城市失败');
  }
};

const saveSalary = async () => {
  try {
    const payload = { ...salaryForm, employeeId: salaryForm.employeeId || null };
    await sendJson('/salaries', 'POST', payload);
    await loadSalaries();
    setFeedback('薪资记录已保存', 'success');
  } catch (err) {
    handleError(err, '保存薪资失败');
  }
};

const saveBenefit = async () => {
  try {
    const payload = { ...benefitForm, employeeId: benefitForm.employeeId || null, cityId: benefitForm.cityId || null };
    await sendJson('/benefits', 'POST', payload);
    await loadBenefits();
    setFeedback('五险一金已保存', 'success');
  } catch (err) {
    handleError(err, '保存五险一金失败');
  }
};

const saveAttendance = async () => {
  try {
    const payload = { ...attendanceForm, employeeId: attendanceForm.employeeId || null };
    await sendJson('/attendance', 'POST', payload);
    await loadAttendance();
    setFeedback('考勤记录已保存', 'success');
  } catch (err) {
    handleError(err, '保存考勤失败');
  }
};

const createLeave = async () => {
  try {
    const payload = { ...leaveForm, employeeId: leaveForm.employeeId || null };
    await sendJson('/leaves', 'POST', payload);
    Object.assign(leaveForm, { employeeId: '', startDate: '', endDate: '', type: '年假', reason: '' });
    await loadLeaves();
    setFeedback('请假申请已创建', 'success');
  } catch (err) {
    handleError(err, '创建请假失败');
  }
};

const approveLeave = async (id, status) => {
  try {
    await fetch(`${apiBase}/leaves/${id}/approve?status=${status}`, { method: 'POST' });
    await loadLeaves();
    setFeedback(status === 'APPROVED' ? '已通过申请' : '已驳回申请', 'success');
  } catch (err) {
    handleError(err, '审批失败');
  }
};

const uploadFile = async () => {
  const file = fileInput.value?.files?.[0];
  if (!file) {
    setFeedback('请选择文件', 'error');
    return;
  }
  try {
    const form = new FormData();
    form.append('file', file);
    form.append('uploader', 'admin');
    const res = await fetch(`${apiBase}/files/upload`, { method: 'POST', body: form });
    if (!res.ok) throw new Error(await res.text());
    await loadFiles();
    setFeedback('文件已上传', 'success');
    fileInput.value.value = '';
  } catch (err) {
    handleError(err, '上传失败');
  }
};

const remove = async (path, successMsg) => {
  try {
    const res = await fetch(`${apiBase}${path}`, { method: 'DELETE' });
    if (!res.ok) throw new Error(await res.text());
    if (successMsg) setFeedback(successMsg, 'success');
  } catch (err) {
    handleError(err, '删除失败');
  }
};

const removeRole = async (id) => {
  await remove(`/roles/${id}`, '角色已删除');
  await loadRoles();
};
const removeEmployee = async (id) => {
  await remove(`/employees/${id}`, '员工已删除');
  await loadEmployees();
};
const removeDepartment = async (id) => {
  await remove(`/departments/${id}`, '部门已删除');
  await loadDepartments();
};
const removeCity = async (id) => {
  await remove(`/cities/${id}`, '城市已删除');
  await loadCities();
};
const removeSalary = async (id) => {
  await remove(`/salaries/${id}`, '薪资记录已删除');
  await loadSalaries();
};
const removeBenefit = async (id) => {
  await remove(`/benefits/${id}`, '五险一金已删除');
  await loadBenefits();
};
const removeAttendance = async (id) => {
  await remove(`/attendance/${id}`, '考勤记录已删除');
  await loadAttendance();
};
const removeFile = async (id) => {
  await remove(`/files/${id}`, '文件记录已删除');
  await loadFiles();
};
</script>
