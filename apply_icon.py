from PIL import Image, ImageDraw
import os

source_image_path = r'C:\Users\Samir\.gemini\antigravity\brain\2e69c650-7da0-469d-91bf-c10c9d2735cf\taskflow_app_icon_1779089465659.png'
base_res_dir = r'C:\Users\Samir\Desktop\vibecoding\Projects\TaskFlow\app\src\main\res'

sizes = {
    'mdpi': 48,
    'hdpi': 72,
    'xhdpi': 96,
    'xxhdpi': 144,
    'xxxhdpi': 192
}

img = Image.open(source_image_path).convert('RGBA')

for density, size in sizes.items():
    folder = os.path.join(base_res_dir, f'mipmap-{density}')
    if not os.path.exists(folder):
        os.makedirs(folder)
    
    resized = img.resize((size, size), Image.Resampling.LANCZOS)
    resized.save(os.path.join(folder, 'ic_launcher.png'))
    
    mask = Image.new('L', (size, size), 0)
    draw = ImageDraw.Draw(mask)
    draw.ellipse((0, 0, size, size), fill=255)
    
    round_img = Image.new('RGBA', (size, size))
    round_img.paste(resized, (0, 0), mask=mask)
    round_img.save(os.path.join(folder, 'ic_launcher_round.png'))

    webp_standard = os.path.join(folder, 'ic_launcher.webp')
    if os.path.exists(webp_standard): os.remove(webp_standard)
    webp_round = os.path.join(folder, 'ic_launcher_round.webp')
    if os.path.exists(webp_round): os.remove(webp_round)

anydpi_dir = os.path.join(base_res_dir, 'mipmap-anydpi-v26')
if os.path.exists(anydpi_dir):
    import shutil
    shutil.rmtree(anydpi_dir)
