import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:60267';

test('UI route /admin/doctor loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/doctor`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/edit_doctor loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/edit_doctor`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/index loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/index`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/patient loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/patient`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin/view_doctor loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/view_doctor`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /admin_login loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin_login`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /change_password loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/change_password`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/comment loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/comment`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/edit_profile loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/edit_profile`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/index loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/index`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor/patient loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor/patient`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /doctor_login loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/doctor_login`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /index loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/index`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /signup loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/signup`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_appointment loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_appointment`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /user_login loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/user_login`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
test('UI route /view_appointment loads', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/view_appointment`);
  if (response.status() >= 400) {
    console.error(`FAILED: ${test.get('name')} - Status: ${response.status()} - URL: ${page.url()}`);
  }
  expect(response.status()).toBeLessThan(400);
  const content = await page.content();
  expect(content).not.toContain('Service Unavailable');
  expect(content).not.toContain('Error 503');
  await expect(page.locator('body')).toBeVisible();
});
