# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> UI route /doctor/edit_profile loads
- Location: functional.spec.ts:93:5

# Error details

```
TypeError: _test.test.get is not a function
```

# Page snapshot

```yaml
- generic [active] [ref=e1]:
  - heading "HTTP ERROR 503 Service Unavailable" [level=2] [ref=e2]
  - table [ref=e3]:
    - rowgroup [ref=e4]:
      - 'row "URI: /doctor/edit_profile" [ref=e5]':
        - rowheader "URI:" [ref=e6]
        - cell "/doctor/edit_profile" [ref=e7]
      - 'row "STATUS: 503" [ref=e8]':
        - rowheader "STATUS:" [ref=e9]
        - cell "503" [ref=e10]
      - 'row "MESSAGE: Service Unavailable" [ref=e11]':
        - rowheader "MESSAGE:" [ref=e12]
        - cell "Service Unavailable" [ref=e13]
      - 'row "SERVLET: -" [ref=e14]':
        - rowheader "SERVLET:" [ref=e15]
        - cell "-" [ref=e16]
  - separator [ref=e17]
  - link "Powered by Jetty:// 9.4.53.v20231009" [ref=e18] [cursor=pointer]:
    - /url: https://eclipse.org/jetty
  - separator [ref=e19]
```

# Test source

```ts
  1   | import { test, expect } from '@playwright/test';
  2   | 
  3   | const baseUrl = process.env.BASE_URL || 'http://localhost:60267';
  4   | 
  5   | test('UI route /admin/doctor loads', async ({ page }) => {
  6   |   const response = await page.goto(`${baseUrl}/admin/doctor`);
  7   |   if (response.status() >= 400) {
  8   |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  9   |   }
  10  |   expect(response.status()).toBeLessThan(400);
  11  |   const content = await page.content();
  12  |   expect(content).not.toContain('Service Unavailable');
  13  |   expect(content).not.toContain('Error 503');
  14  |   await expect(page.locator('body')).toBeVisible();
  15  | });
  16  | test('UI route /admin/edit_doctor loads', async ({ page }) => {
  17  |   const response = await page.goto(`${baseUrl}/admin/edit_doctor`);
  18  |   if (response.status() >= 400) {
  19  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  20  |   }
  21  |   expect(response.status()).toBeLessThan(400);
  22  |   const content = await page.content();
  23  |   expect(content).not.toContain('Service Unavailable');
  24  |   expect(content).not.toContain('Error 503');
  25  |   await expect(page.locator('body')).toBeVisible();
  26  | });
  27  | test('UI route /admin/index loads', async ({ page }) => {
  28  |   const response = await page.goto(`${baseUrl}/admin/index`);
  29  |   if (response.status() >= 400) {
  30  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  31  |   }
  32  |   expect(response.status()).toBeLessThan(400);
  33  |   const content = await page.content();
  34  |   expect(content).not.toContain('Service Unavailable');
  35  |   expect(content).not.toContain('Error 503');
  36  |   await expect(page.locator('body')).toBeVisible();
  37  | });
  38  | test('UI route /admin/patient loads', async ({ page }) => {
  39  |   const response = await page.goto(`${baseUrl}/admin/patient`);
  40  |   if (response.status() >= 400) {
  41  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  42  |   }
  43  |   expect(response.status()).toBeLessThan(400);
  44  |   const content = await page.content();
  45  |   expect(content).not.toContain('Service Unavailable');
  46  |   expect(content).not.toContain('Error 503');
  47  |   await expect(page.locator('body')).toBeVisible();
  48  | });
  49  | test('UI route /admin/view_doctor loads', async ({ page }) => {
  50  |   const response = await page.goto(`${baseUrl}/admin/view_doctor`);
  51  |   if (response.status() >= 400) {
  52  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  53  |   }
  54  |   expect(response.status()).toBeLessThan(400);
  55  |   const content = await page.content();
  56  |   expect(content).not.toContain('Service Unavailable');
  57  |   expect(content).not.toContain('Error 503');
  58  |   await expect(page.locator('body')).toBeVisible();
  59  | });
  60  | test('UI route /admin_login loads', async ({ page }) => {
  61  |   const response = await page.goto(`${baseUrl}/admin_login`);
  62  |   if (response.status() >= 400) {
  63  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  64  |   }
  65  |   expect(response.status()).toBeLessThan(400);
  66  |   const content = await page.content();
  67  |   expect(content).not.toContain('Service Unavailable');
  68  |   expect(content).not.toContain('Error 503');
  69  |   await expect(page.locator('body')).toBeVisible();
  70  | });
  71  | test('UI route /change_password loads', async ({ page }) => {
  72  |   const response = await page.goto(`${baseUrl}/change_password`);
  73  |   if (response.status() >= 400) {
  74  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  75  |   }
  76  |   expect(response.status()).toBeLessThan(400);
  77  |   const content = await page.content();
  78  |   expect(content).not.toContain('Service Unavailable');
  79  |   expect(content).not.toContain('Error 503');
  80  |   await expect(page.locator('body')).toBeVisible();
  81  | });
  82  | test('UI route /doctor/comment loads', async ({ page }) => {
  83  |   const response = await page.goto(`${baseUrl}/doctor/comment`);
  84  |   if (response.status() >= 400) {
  85  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  86  |   }
  87  |   expect(response.status()).toBeLessThan(400);
  88  |   const content = await page.content();
  89  |   expect(content).not.toContain('Service Unavailable');
  90  |   expect(content).not.toContain('Error 503');
  91  |   await expect(page.locator('body')).toBeVisible();
  92  | });
  93  | test('UI route /doctor/edit_profile loads', async ({ page }) => {
  94  |   const response = await page.goto(`${baseUrl}/doctor/edit_profile`);
  95  |   if (response.status() >= 400) {
> 96  |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
      |                                   ^ TypeError: _test.test.get is not a function
  97  |   }
  98  |   expect(response.status()).toBeLessThan(400);
  99  |   const content = await page.content();
  100 |   expect(content).not.toContain('Service Unavailable');
  101 |   expect(content).not.toContain('Error 503');
  102 |   await expect(page.locator('body')).toBeVisible();
  103 | });
  104 | test('UI route /doctor/index loads', async ({ page }) => {
  105 |   const response = await page.goto(`${baseUrl}/doctor/index`);
  106 |   if (response.status() >= 400) {
  107 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  108 |   }
  109 |   expect(response.status()).toBeLessThan(400);
  110 |   const content = await page.content();
  111 |   expect(content).not.toContain('Service Unavailable');
  112 |   expect(content).not.toContain('Error 503');
  113 |   await expect(page.locator('body')).toBeVisible();
  114 | });
  115 | test('UI route /doctor/patient loads', async ({ page }) => {
  116 |   const response = await page.goto(`${baseUrl}/doctor/patient`);
  117 |   if (response.status() >= 400) {
  118 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  119 |   }
  120 |   expect(response.status()).toBeLessThan(400);
  121 |   const content = await page.content();
  122 |   expect(content).not.toContain('Service Unavailable');
  123 |   expect(content).not.toContain('Error 503');
  124 |   await expect(page.locator('body')).toBeVisible();
  125 | });
  126 | test('UI route /doctor_login loads', async ({ page }) => {
  127 |   const response = await page.goto(`${baseUrl}/doctor_login`);
  128 |   if (response.status() >= 400) {
  129 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  130 |   }
  131 |   expect(response.status()).toBeLessThan(400);
  132 |   const content = await page.content();
  133 |   expect(content).not.toContain('Service Unavailable');
  134 |   expect(content).not.toContain('Error 503');
  135 |   await expect(page.locator('body')).toBeVisible();
  136 | });
  137 | test('UI route /index loads', async ({ page }) => {
  138 |   const response = await page.goto(`${baseUrl}/index`);
  139 |   if (response.status() >= 400) {
  140 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  141 |   }
  142 |   expect(response.status()).toBeLessThan(400);
  143 |   const content = await page.content();
  144 |   expect(content).not.toContain('Service Unavailable');
  145 |   expect(content).not.toContain('Error 503');
  146 |   await expect(page.locator('body')).toBeVisible();
  147 | });
  148 | test('UI route /signup loads', async ({ page }) => {
  149 |   const response = await page.goto(`${baseUrl}/signup`);
  150 |   if (response.status() >= 400) {
  151 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  152 |   }
  153 |   expect(response.status()).toBeLessThan(400);
  154 |   const content = await page.content();
  155 |   expect(content).not.toContain('Service Unavailable');
  156 |   expect(content).not.toContain('Error 503');
  157 |   await expect(page.locator('body')).toBeVisible();
  158 | });
  159 | test('UI route /user_appointment loads', async ({ page }) => {
  160 |   const response = await page.goto(`${baseUrl}/user_appointment`);
  161 |   if (response.status() >= 400) {
  162 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  163 |   }
  164 |   expect(response.status()).toBeLessThan(400);
  165 |   const content = await page.content();
  166 |   expect(content).not.toContain('Service Unavailable');
  167 |   expect(content).not.toContain('Error 503');
  168 |   await expect(page.locator('body')).toBeVisible();
  169 | });
  170 | test('UI route /user_login loads', async ({ page }) => {
  171 |   const response = await page.goto(`${baseUrl}/user_login`);
  172 |   if (response.status() >= 400) {
  173 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  174 |   }
  175 |   expect(response.status()).toBeLessThan(400);
  176 |   const content = await page.content();
  177 |   expect(content).not.toContain('Service Unavailable');
  178 |   expect(content).not.toContain('Error 503');
  179 |   await expect(page.locator('body')).toBeVisible();
  180 | });
  181 | test('UI route /view_appointment loads', async ({ page }) => {
  182 |   const response = await page.goto(`${baseUrl}/view_appointment`);
  183 |   if (response.status() >= 400) {
  184 |     console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  185 |   }
  186 |   expect(response.status()).toBeLessThan(400);
  187 |   const content = await page.content();
  188 |   expect(content).not.toContain('Service Unavailable');
  189 |   expect(content).not.toContain('Error 503');
  190 |   await expect(page.locator('body')).toBeVisible();
  191 | });
  192 | 
```